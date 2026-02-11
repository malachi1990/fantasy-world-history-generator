enum class GenerateLevel {
    MINIMAL, // only generate the skeleton of the story, ie, what types of events happen in an age
    MODERATE, // generate the skeleton, but also seed in random, non faction events (such as the founding of cities, founding of smaller factions, etc)
    MAXIMAL; // generate everything
}