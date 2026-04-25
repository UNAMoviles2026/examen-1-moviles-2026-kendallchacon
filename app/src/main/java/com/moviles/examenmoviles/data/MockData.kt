package com.moviles.examenmoviles.data

import com.moviles.examenmoviles.model.CoworkingSpace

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
            imageUrl = "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&q=80&w=1000"
        ),
        CoworkingSpace(
            id = "2",
            name = "Creative Corner",
            description = "Perfect for designers and artists. Plenty of natural light and inspiring decor.",
            location = "Escazú, Avenida Escazú",
            capacity = 10,
            pricePerHour = 12.0,
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1527192491265-7e15c55b1ed2?auto=format&fit=crop&q=80&w=1000"
        ),
        CoworkingSpace(
            id = "3",
            name = "Quiet Zone",
            description = "A silent environment for focused work and study sessions. Private booths available.",
            location = "Heredia, UltraPark",
            capacity = 15,
            pricePerHour = 10.0,
            isAvailable = false,
            imageUrl = "https://images.unsplash.com/photo-1497366811353-6870744d04b2?auto=format&fit=crop&q=80&w=1000"
        ),
        CoworkingSpace(
            id = "4",
            name = "Executive Suite",
            description = "Premium office space for business meetings and executive work. High-end amenities included.",
            location = "Santa Ana, Forum 1",
            capacity = 5,
            pricePerHour = 25.0,
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1431540015161-0bf868a2d407?auto=format&fit=crop&q=80&w=1000"
        ),
        CoworkingSpace(
            id = "5",
            name = "The Garage",
            description = "Industrial style workshop and office space. Great for collaborative projects and networking.",
            location = "Cartago, Tech Park",
            capacity = 30,
            pricePerHour = 8.0,
            isAvailable = true,
            imageUrl = "https://images.unsplash.com/photo-1556761175-b413da4baf72?auto=format&fit=crop&q=80&w=1000"
        )
    )
}
