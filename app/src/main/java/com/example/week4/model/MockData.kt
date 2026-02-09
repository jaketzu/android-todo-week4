package com.example.week4.model

import java.util.Calendar


fun mockData(): List<Task> {
    val calendarDate = Calendar.getInstance()
    calendarDate.set(Calendar.YEAR, 2026)
    calendarDate.set(Calendar.MONTH, Calendar.FEBRUARY)
    calendarDate.set(Calendar.DAY_OF_MONTH, 6)
    calendarDate.set(Calendar.HOUR_OF_DAY, 2)
    calendarDate.set(Calendar.MINUTE, 0)
    calendarDate.set(Calendar.SECOND, 0)

    val tasks: MutableList<Task> = mutableListOf()

    tasks.add(
        Task(
            title = "Rakenna sovellus loppuun",
            description = "Tuota Android sovellus käyttäen Android Studiota IDE:nä ja kielenä Kotlinia.",
            priority = Task.Priority.HIGH,
            dueDate = calendarDate.time
        )
    )

    calendarDate.set(Calendar.DAY_OF_MONTH, 7)

    tasks.add(
        Task(
            title = "Lataa projekti Githubiin",
            description = "Puske projekti Githubiin käyttäen Gittiä ja rakenna sovellus, jonka jälkeen tee uusi release sovellukselle.",
            priority = Task.Priority.MEDIUM,
            dueDate = calendarDate.time
        )
    )

    calendarDate.set(Calendar.DAY_OF_MONTH, 8)

    tasks.add(
        Task(
            title = "Kuvaa esitysvideo",
            description = "Kuvaa lyhyt esittelyvideo, jossa näytät sovelluksen toiminnan vertaisarvioijalle.",
            priority = Task.Priority.MEDIUM,
            dueDate = calendarDate.time
        )
    )

    calendarDate.set(Calendar.DAY_OF_MONTH, 9)

    tasks.add(
        Task(
            title = "Nuku",
            description = "Krooh pyyh zZZzz.",
            priority = Task.Priority.LOW,
            dueDate = calendarDate.time
        )
    )

    return tasks
}