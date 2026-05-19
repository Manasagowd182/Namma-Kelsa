package com.nammakelsa.app.utils

import com.nammakelsa.app.models.Worker

object DummyData {
    val workers = listOf(
        Worker(
            id = "dummy1",
            name = "Rajesh Kumar",
            skillType = "Painter",
            dailyRate = 600.0,
            available = true,
            phone = "9876543210",
            bio = "Experienced house painter with 10 years of experience in interior and exterior painting."
        ),
        Worker(
            id = "dummy2",
            name = "Suresh Raina",
            skillType = "Plumber",
            dailyRate = 500.0,
            available = true,
            phone = "9876543211",
            bio = "Expert in fixing leakages, pipe installations, and bathroom fittings."
        ),
        Worker(
            id = "dummy3",
            name = "Anita Devi",
            skillType = "Cleaner",
            dailyRate = 400.0,
            available = true,
            phone = "9876543212",
            bio = "Specialized in deep cleaning and home maintenance services."
        ),
        Worker(
            id = "dummy4",
            name = "Mohan Singh",
            skillType = "Electrician",
            dailyRate = 700.0,
            available = true,
            phone = "9876543213",
            bio = "Certified electrician for all types of home wiring and appliance repairs."
        ),
        Worker(
            id = "dummy5",
            name = "Priya Lakshmi",
            skillType = "Tailor",
            dailyRate = 450.0,
            available = true,
            phone = "9876543214",
            bio = "Professional tailor for custom clothing and alterations."
        )
    )
}
