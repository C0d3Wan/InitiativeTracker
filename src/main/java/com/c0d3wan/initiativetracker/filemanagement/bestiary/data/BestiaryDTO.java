package com.c0d3wan.initiativetracker.filemanagement.bestiary.data;

import java.util.List;
import java.util.Map;

/**
 * Root Data Transfer Object (DTO) representing the serialized structure of a bestiary
 * collection containing a list of monster stat blocks.
 */
public class BestiaryDTO {
    private List<Monster> monsters;

    /**
     * Retrieves the list of monsters contained in this bestiary payload.
     *
     * @return the list of {@link Monster} objects
     */
    public List<Monster> getMonsters() {
        return monsters;
    }

    /**
     * Sets the list of monsters contained in this bestiary payload.
     *
     * @param monsters the list of {@link Monster} objects to assign
     */
    public void setMonsters(List<Monster> monsters) {
        this.monsters = monsters;
    }

    /**
     * Represents a complete D&D 5e monster stat block, including core attributes,
     * movement speeds, ability scores, resistances, traits, and combat actions.
     */
    public static class Monster {
        private String name;
        private String groupName;
        private List<String> subgroups;
        private List<String> tags;
        private String type;
        private String size;
        private String alignment;
        private int armorClass;
        private HitPoints hitPoints;
        private String challengeRating;
        private int experiencePoints;
        private boolean isOfficial = true;

        private Map<String, Integer> speed;
        private List<String> senses;
        private List<String> languages;

        private Map<String, Integer> stats;
        private Map<String, Integer> skills;
        private Map<String, Integer> savingThrows;

        private List<String> damageResistances;
        private List<String> damageVulnerabilities;
        private List<String> damageImmunities;
        private List<String> conditionImmunities;

        private List<Feature> traits;
        private List<Feature> actions;
        private List<Feature> reactions;

        private ActionGroup legendaryActions;
        private ActionGroup lairActions;

        /**
         * Encapsulates a monster's static average hit points and hit dice roll formula.
         */
        public static class HitPoints {
            private int average;
            private String formula;

            /**
             * Retrieves the static average hit points.
             *
             * @return the average HP value
             */
            public int getAverage() { return average; }

            /**
             * Sets the static average hit points.
             *
             * @param average the average HP value to assign
             */
            public void setAverage(int average) { this.average = average; }

            /**
             * Retrieves the hit dice formula (e.g., {@code "2d8 + 2"}).
             *
             * @return the HP dice formula string
             */
            public String getFormula() { return formula; }

            /**
             * Sets the hit dice formula.
             *
             * @param formula the HP dice formula string to assign
             */
            public void setFormula(String formula) { this.formula = formula; }
        }

        /**
         * Represents a named monster trait, action, reaction, or special ability
         * paired with its rules' description.
         */
        public static class Feature {
            private String name;
            private String description;

            /**
             * Retrieves the name of the feature or action.
             *
             * @return the feature name
             */
            public String getName() { return name; }

            /**
             * Sets the name of the feature or action.
             *
             * @param name the feature name to assign
             */
            public void setName(String name) { this.name = name; }

            /**
             * Retrieves the rules text description of the feature or action.
             *
             * @return the feature description
             */
            public String getDescription() { return description; }

            /**
             * Sets the rules text description of the feature or action.
             *
             * @param description the feature description to assign
             */
            public void setDescription(String description) { this.description = description; }
        }

        /**
         * Represents a grouped collection of special actions (such as legendary or lair actions)
         * accompanied by an optional introductory rules description.
         */
        public static class ActionGroup {
            private String description;
            private List<Feature> actions;

            /**
             * Retrieves the introductory description for this action group.
             *
             * @return the group description
             */
            public String getDescription() { return description; }

            /**
             * Sets the introductory description for this action group.
             *
             * @param description the group description to assign
             */
            public void setDescription(String description) { this.description = description; }

            /**
             * Retrieves the list of individual actions within this group.
             *
             * @return the list of {@link Feature} actions
             */
            public List<Feature> getActions() { return actions; }

            /**
             * Sets the list of individual actions within this group.
             *
             * @param actions the list of {@link Feature} actions to assign
             */
            public void setActions(List<Feature> actions) { this.actions = actions; }
        }

        /**
         * Retrieves the monster's display name.
         *
         * @return the monster name
         */
        public String getName() { return name; }

        /**
         * Sets the monster's display name.
         *
         * @param name the monster name to assign
         */
        public void setName(String name) { this.name = name; }

        /**
         * Retrieves the primary category group name used for bestiary organisation.
         *
         * @return the primary group name
         */
        public String getGroupName() { return groupName; }

        /**
         * Sets the primary category group name used for bestiary organisation.
         *
         * @param groupName the primary group name to assign
         */
        public void setGroupName(String groupName) { this.groupName = groupName; }

        /**
         * Retrieves the list of secondary subgroup classifications.
         *
         * @return the list of subgroup strings
         */
        public List<String> getSubgroups() { return subgroups; }

        /**
         * Sets the list of secondary subgroup classifications.
         *
         * @param subgroups the list of subgroup strings to assign
         */
        public void setSubgroups(List<String> subgroups) { this.subgroups = subgroups; }

        /**
         * Retrieves the descriptive tags associated with this monster.
         *
         * @return the list of tag strings
         */
        public List<String> getTags() { return tags; }

        /**
         * Sets the descriptive tags associated with this monster.
         *
         * @param tags the list of tag strings to assign
         */
        public void setTags(List<String> tags) { this.tags = tags; }

        /**
         * Retrieves the creature type (e.g., {@code "Humanoid"}, {@code "Dragon"}, {@code "Undead"}).
         *
         * @return the creature type
         */
        public String getType() { return type; }

        /**
         * Sets the creature type.
         *
         * @param type the creature type to assign
         */
        public void setType(String type) { this.type = type; }

        /**
         * Retrieves the creature size category (e.g., {@code "Medium"}, {@code "Large"}).
         *
         * @return the creature size
         */
        public String getSize() { return size; }

        /**
         * Sets the creature size category.
         *
         * @param size the creature size to assign
         */
        public void setSize(String size) { this.size = size; }

        /**
         * Retrieves the creature alignment string.
         *
         * @return the alignment string
         */
        public String getAlignment() { return alignment; }

        /**
         * Sets the creature alignment string.
         *
         * @param alignment the alignment string to assign
         */
        public void setAlignment(String alignment) { this.alignment = alignment; }

        /**
         * Retrieves the monster's Armour Class (AC).
         *
         * @return the armour class value
         */
        public int getArmorClass() { return armorClass; }

        /**
         * Sets the monster's Armour Class (AC).
         *
         * @param armorClass the armour class value to assign
         */
        public void setArmorClass(int armorClass) { this.armorClass = armorClass; }

        /**
         * Retrieves the monster's hit points structure.
         *
         * @return the {@link HitPoints} object
         */
        public HitPoints getHitPoints() { return hitPoints; }

        /**
         * Sets the monster's hit points structure.
         *
         * @param hitPoints the {@link HitPoints} object to assign
         */
        public void setHitPoints(HitPoints hitPoints) { this.hitPoints = hitPoints; }

        /**
         * Retrieves the Challenge Rating (CR) string.
         *
         * @return the challenge rating
         */
        public String getChallengeRating() { return challengeRating; }

        /**
         * Sets the Challenge Rating (CR) string.
         *
         * @param challengeRating the challenge rating to assign
         */
        public void setChallengeRating(String challengeRating) { this.challengeRating = challengeRating; }

        /**
         * Retrieves the Experience Points (XP) awarded for defeating this monster.
         *
         * @return the XP value
         */
        public int getExperiencePoints() { return experiencePoints; }

        /**
         * Sets the Experience Points (XP) awarded for defeating this monster.
         *
         * @param experiencePoints the XP value to assign
         */
        public void setExperiencePoints(int experiencePoints) { this.experiencePoints = experiencePoints; }

        /**
         * Indicates whether this record originates from official source material rather than user homebrew.
         *
         * @return {@code true} if official; {@code false} if user-created homebrew
         */
        public boolean isOfficial() { return isOfficial; }

        /**
         * Sets whether this record originates from official source material.
         *
         * @param official {@code true} for official entries, {@code false} for homebrew
         */
        public void setOfficial(boolean official) { isOfficial = official; }

        /**
         * Retrieves a map of movement modes (e.g., {@code "walk"}, {@code "fly"}) to speeds in feet.
         *
         * @return the speed map
         */
        public Map<String, Integer> getSpeed() { return speed; }

        /**
         * Sets the map of movement modes to speeds in feet.
         *
         * @param speed the speed map to assign
         */
        public void setSpeed(Map<String, Integer> speed) { this.speed = speed; }

        /**
         * Retrieves the list of special senses and passive perception entries.
         *
         * @return the list of sense strings
         */
        public List<String> getSenses() { return senses; }

        /**
         * Sets the list of special senses and passive perception entries.
         *
         * @param senses the list of sense strings to assign
         */
        public void setSenses(List<String> senses) { this.senses = senses; }

        /**
         * Retrieves the list of languages spoken or understood by the monster.
         *
         * @return the list of language strings
         */
        public List<String> getLanguages() { return languages; }

        /**
         * Sets the list of languages spoken or understood by the monster.
         *
         * @param languages the list of language strings to assign
         */
        public void setLanguages(List<String> languages) { this.languages = languages; }

        /**
         * Retrieves a map of core ability score names to numeric values.
         *
         * @return the ability score map
         */
        public Map<String, Integer> getStats() { return stats; }

        /**
         * Sets the map of core ability score names to numeric values.
         *
         * @param stats the ability score map to assign
         */
        public void setStats(Map<String, Integer> stats) { this.stats = stats; }

        /**
         * Retrieves a map of proficient skill names to total modifier bonuses.
         *
         * @return the skill bonus map
         */
        public Map<String, Integer> getSkills() { return skills; }

        /**
         * Sets the map of proficient skill names to total modifier bonuses.
         *
         * @param skills the skill bonus map to assign
         */
        public void setSkills(Map<String, Integer> skills) { this.skills = skills; }

        /**
         * Retrieves a map of proficient saving throw abilities to total modifier bonuses.
         *
         * @return the saving throw bonus map
         */
        public Map<String, Integer> getSavingThrows() { return savingThrows; }

        /**
         * Sets the map of proficient saving throw abilities to total modifier bonuses.
         *
         * @param savingThrows the saving throw bonus map to assign
         */
        public void setSavingThrows(Map<String, Integer> savingThrows) { this.savingThrows = savingThrows; }

        /**
         * Retrieves the list of damage types to which the monster is resistant.
         *
         * @return the list of damage resistances
         */
        public List<String> getDamageResistances() { return damageResistances; }

        /**
         * Sets the list of damage types to which the monster is resistant.
         *
         * @param damageResistances the list of damage resistances to assign
         */
        public void setDamageResistances(List<String> damageResistances) { this.damageResistances = damageResistances; }

        /**
         * Retrieves the list of damage types to which the monster is vulnerable.
         *
         * @return the list of damage vulnerabilities
         */
        public List<String> getDamageVulnerabilities() { return damageVulnerabilities; }

        /**
         * Sets the list of damage types to which the monster is vulnerable.
         *
         * @param damageVulnerabilities the list of damage vulnerabilities to assign
         */
        public void setDamageVulnerabilities(List<String> damageVulnerabilities) { this.damageVulnerabilities = damageVulnerabilities; }

        /**
         * Retrieves the list of damage types to which the monster is immune.
         *
         * @return the list of damage immunities
         */
        public List<String> getDamageImmunities() { return damageImmunities; }

        /**
         * Sets the list of damage types to which the monster is immune.
         *
         * @param damageImmunities the list of damage immunities to assign
         */
        public void setDamageImmunities(List<String> damageImmunities) { this.damageImmunities = damageImmunities; }

        /**
         * Retrieves the list of status conditions to which the monster is immune.
         *
         * @return the list of condition immunities
         */
        public List<String> getConditionImmunities() { return conditionImmunities; }

        /**
         * Sets the list of status conditions to which the monster is immune.
         *
         * @param conditionImmunities the list of condition immunities to assign
         */
        public void setConditionImmunities(List<String> conditionImmunities) { this.conditionImmunities = conditionImmunities; }

        /**
         * Retrieves the list of passive traits possessed by the monster.
         *
         * @return the list of trait {@link Feature} items
         */
        public List<Feature> getTraits() { return traits; }

        /**
         * Sets the list of passive traits possessed by the monster.
         *
         * @param traits the list of trait {@link Feature} items to assign
         */
        public void setTraits(List<Feature> traits) { this.traits = traits; }

        /**
         * Retrieves the list of standard combat actions available to the monster.
         *
         * @return the list of action {@link Feature} items
         */
        public List<Feature> getActions() { return actions; }

        /**
         * Sets the list of standard combat actions available to the monster.
         *
         * @param actions the list of action {@link Feature} items to assign
         */
        public void setActions(List<Feature> actions) { this.actions = actions; }

        /**
         * Retrieves the list of reactions available to the monster.
         *
         * @return the list of reaction {@link Feature} items
         */
        public List<Feature> getReactions() { return reactions; }

        /**
         * Sets the list of reactions available to the monster.
         *
         * @param reactions the list of reaction {@link Feature} items to assign
         */
        public void setReactions(List<Feature> reactions) { this.reactions = reactions; }

        /**
         * Retrieves the legendary actions group for the monster, if applicable.
         *
         * @return the legendary {@link ActionGroup}
         */
        public ActionGroup getLegendaryActions() { return legendaryActions; }

        /**
         * Sets the legendary actions group for the monster.
         *
         * @param legendaryActions the legendary {@link ActionGroup} to assign
         */
        public void setLegendaryActions(ActionGroup legendaryActions) { this.legendaryActions = legendaryActions; }

        /**
         * Retrieves the lair actions group for the monster, if applicable.
         *
         * @return the lair {@link ActionGroup}
         */
        public ActionGroup getLairActions() { return lairActions; }

        /**
         * Sets the lair actions group for the monster.
         *
         * @param lairActions the lair {@link ActionGroup} to assign
         */
        public void setLairActions(ActionGroup lairActions) { this.lairActions = lairActions; }
    }
}