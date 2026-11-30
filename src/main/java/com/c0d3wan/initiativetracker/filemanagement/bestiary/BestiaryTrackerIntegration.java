package com.c0d3wan.initiativetracker.filemanagement.bestiary;

import com.c0d3wan.initiativetracker.characters.CharacterManager;
import com.c0d3wan.initiativetracker.characters.NonePlayerCharacter;
import com.c0d3wan.initiativetracker.characters.data.CharacterType;
import com.c0d3wan.initiativetracker.characters.data.DeathStatus;
import com.c0d3wan.initiativetracker.filemanagement.bestiary.data.BestiaryDTO;
import com.c0d3wan.initiativetracker.filemanagement.bestiary.data.HPMode;

/**
 * Utility bridge responsible for instantiating {@link NonePlayerCharacter} combatants from
 * {@link BestiaryDatabase} templates and registering them into the active {@link CharacterManager}.
 */
public class BestiaryTrackerIntegration {

    /**
     * Adds one or more instances of a bestiary monster to the initiative tracker using
     * automatically rolled initiative ({@code 1d20 + Dexterity modifier}).
     *
     * @param characterManager the active combat roster manager
     * @param monsterName      the exact bestiary name of the monster template
     * @param customName       an optional display name override (blank uses the monster's default name)
     * @param count            the number of monster instances to spawn (numbered sequentially if &gt; 1)
     * @param hpMode           the {@link HPMode} strategy used to determine starting hit points
     * @param manualHp         the explicit hit point value used when {@code hpMode} is {@link HPMode#CUSTOM}
     * @return {@code true} if the monster was found and added; {@code false} otherwise
     */
    public static boolean addMonsterToTracker(CharacterManager characterManager, String monsterName, String customName, int count, HPMode hpMode, int manualHp) {
        return addMonsterToTracker(characterManager, monsterName, customName, count, hpMode, manualHp, null);
    }

    /**
     * Adds one or more instances of a bestiary monster to the initiative tracker with
     * configurable hit point calculation and optional manual initiative override.
     *
     * @param characterManager the active combat roster manager
     * @param monsterName      the exact bestiary name of the monster template
     * @param customName       an optional display name override (blank uses the monster's default name)
     * @param count            the number of monster instances to spawn (numbered sequentially if &gt; 1)
     * @param hpMode           the {@link HPMode} strategy used to determine starting hit points
     * @param manualHp         the explicit hit point value used when {@code hpMode} is {@link HPMode#CUSTOM}
     * @param manualInit       an explicit initiative roll value, or {@code null} to roll {@code 1d20 + Dex modifier}
     * @return {@code true} if the monster was found and added; {@code false} otherwise
     */
    public static boolean addMonsterToTracker(CharacterManager characterManager, String monsterName, String customName, int count, HPMode hpMode, int manualHp, Integer manualInit) {
        BestiaryDTO.Monster monster = BestiaryDatabase.findMonsterByName(monsterName).orElse(null);
        if (monster == null || characterManager == null) {
            return false;
        }

        for (int i = 0; i < count; i++) {
            int assignedHp = switch (hpMode) {
                case AVERAGE -> monster.getHitPoints() != null ? monster.getHitPoints().getAverage() : 10;
                case ROLL -> evaluateHpFormula(monster.getHitPoints() != null ? monster.getHitPoints().getFormula() : "2d8");
                case MAX -> calculateMaxHp(monster.getHitPoints() != null ? monster.getHitPoints().getFormula() : "2d8");
                case CUSTOM -> manualHp;
            };

            String baseName = (customName == null || customName.isBlank()) ? monster.getName() : customName.trim();
            String combatantName = (count > 1) ? baseName + " " + (i + 1) : baseName;

            int dexScore = 10;
            if (monster.getStats() != null && monster.getStats().containsKey("dexterity")) {
                dexScore = monster.getStats().get("dexterity");
            }
            int dexMod = (dexScore - 10) / 2;

            int initiativeValue = manualInit != null ? manualInit : ((int) (Math.random() * 20) + 1 + dexMod);

            NonePlayerCharacter npc = new NonePlayerCharacter(
                    combatantName,
                    initiativeValue,
                    dexScore,
                    assignedHp,
                    CharacterType.ENEMY,
                    DeathStatus.ALIVE
            );

            characterManager.addCharacter(npc);
        }

        return true;
    }

    /**
     * Parses a standard dice formula (e.g., {@code "2d8 + 2"}) and calculates its expected average value.
     *
     * @param formula the dice formula string to evaluate
     * @return the calculated hit point value, or {@code 10} if the formula is null or malformed
     */
    private static int evaluateHpFormula(String formula) {
        try {
            if (formula == null || !formula.contains("d")) return 10;
            String[] parts = formula.split("\\+");
            String[] diceParts = parts[0].trim().split("d");
            int count = Integer.parseInt(diceParts[0]);
            int sides = Integer.parseInt(diceParts[1]);
            int modifier = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 0;
            return (count * ((sides + 1) / 2)) + modifier;
        } catch (Exception e) {
            return 10;
        }
    }

    /**
     * Parses a standard dice formula (e.g., {@code "2d8 + 2"}) and computes its maximum possible result.
     *
     * @param formula the dice formula string to evaluate
     * @return the maximum possible hit point value, or {@code 15} if the formula is null or malformed
     */
    private static int calculateMaxHp(String formula) {
        try {
            if (formula == null || !formula.contains("d")) return 15;
            String[] parts = formula.split("\\+");
            String[] diceParts = parts[0].trim().split("d");
            int count = Integer.parseInt(diceParts[0]);
            int sides = Integer.parseInt(diceParts[1]);
            int modifier = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 0;
            return (count * sides) + modifier;
        } catch (Exception e) {
            return 15;
        }
    }
}