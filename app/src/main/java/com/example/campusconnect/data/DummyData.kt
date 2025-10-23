package com.example.campusconnect.data

import com.example.aiusing_college_datting_app.R

object DummyData {

    val users = listOf(
        User(
            id = "1",
            name = "Alex",
            age = 21,
            course = "Computer Science",
            bio = "Aspiring developer and coffee enthusiast. Seeking study buddies!",
            interests = listOf("Coding", "Coffee", "Gaming"),
            profilePic = R.drawable.male_student,
            additionalPhotos = listOf(R.drawable.male2, R.drawable.male3)
        ),
        User(
            id = "2",
            name = "Sarah",
            age = 20,
            course = "Graphic Design",
            bio = "Creative soul who loves painting and hiking. Let's explore together!",
            interests = listOf("Art", "Hiking", "Photography"),
            profilePic = R.drawable.female_student,
            additionalPhotos = listOf(R.drawable.female2, R.drawable.femlae3)
        ),
        User(
            id = "3",
            name = "James",
            age = 22,
            course = "Mechanical Engineering",
            bio = "Building robots and hitting the gym. Looking for a workout partner.",
            interests = listOf("Robotics", "Fitness", "Movies"),
            profilePic = R.drawable.male2,
            additionalPhotos = listOf(R.drawable.male_student, R.drawable.male3)
        ),
        User(
            id = "4",
            name = "Emily",
            age = 19,
            course = "Literature",
            bio = "Bookworm and tea lover. Always down for a deep conversation.",
            interests = listOf("Reading", "Tea", "Music"),
            profilePic = R.drawable.female2,
            additionalPhotos = listOf(R.drawable.female_student, R.drawable.femlae3)
        )
    )

    val currentUser = users.first()

    val conversations = listOf(
        User(
            id = "5",
            name = "Freeborn Frank",
            age = 23,
            course = "Business",
            bio = "",
            interests = emptyList(),
            profilePic = R.drawable.male3
        ),
        User(
            id = "6",
            name = "Princess Jaylon",
            age = 20,
            course = "Nursing",
            bio = "",
            interests = emptyList(),
            profilePic = R.drawable.femlae3
        )
    )
}
