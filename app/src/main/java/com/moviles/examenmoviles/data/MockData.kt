package com.moviles.examenmoviles.data

import com.moviles.examenmoviles.model.CoworkingSpace
import com.moviles.examenmoviles.R

object MockData {
    val spaces = listOf(
        CoworkingSpace(
            id = "1",
            name = "Innovation Hub",
            description = "A modern space for tech enthusiasts and startups. Equipped with high-speed internet and ergonomic furniture.",
            location = "San José, Downtown",
            capacity = 20,
            pricePerHour = 15.0,
            isAvailable = true,
            imageRes = R.drawable.coworking_space
        ),
        CoworkingSpace(
            id = "2",
            name = "Creative Corner",
            description = "Perfect for designers and artists. Plenty of natural light and inspiring decor.",
            location = "Escazú, Avenida Escazú",
            capacity = 10,
            pricePerHour = 12.0,
            isAvailable = true,
            imageRes = R.drawable.coworking_space
        ),
        CoworkingSpace(
            id = "3",
            name = "Quiet Zone",
            description = "A silent environment for focused work and study sessions. Private booths available.",
            location = "Heredia, UltraPark",
            capacity = 15,
            pricePerHour = 10.0,
            isAvailable = false,
            imageRes = R.drawable.coworking_space
        ),
        CoworkingSpace(
            id = "4",
            name = "Executive Suite",
            description = "Premium office space for business meetings and executive work. High-end amenities included.",
            location = "Santa Ana, Forum 1",
            capacity = 5,
            pricePerHour = 25.0,
            isAvailable = true,
            imageRes = R.drawable.coworking_space
        ),
        CoworkingSpace(
            id = "5",
            name = "The Garage",
            description = "Industrial style workshop and office space. Great for collaborative projects and networking.",
            location = "Cartago, Tech Park",
            capacity = 30,
            pricePerHour = 8.0,
            isAvailable = true,
            imageRes = R.drawable.coworking_space
        )
    )
}
