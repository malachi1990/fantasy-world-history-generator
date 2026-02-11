enum class Event {
    START, // represents the start of the faction (may not always be used)
    PEAK, // represents a high point of a faction
    LOW, // weak point of a faction
    PARADIGM, //represents something that alters the nature of the faction; could be good, ill,
    CONVERGENCE; // represents an event that impacts multiple factions; such as a teamup or faction war
}