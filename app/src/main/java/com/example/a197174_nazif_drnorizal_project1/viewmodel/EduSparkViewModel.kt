
package com.example.a197174_nazif_drnorizal_project1.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.a197174_nazif_drnorizal_project1.data.ClassData
import com.example.a197174_nazif_drnorizal_project1.data.sampleClasses

class EduSparkViewModel : ViewModel() {

    // Available classes
    val availableClasses = sampleClasses

    // Selected class
    val selectedClass = mutableStateOf<ClassData?>(null)

    // Student information
    val studentName = mutableStateOf("Student Name")
    val matricNumber = mutableStateOf("A197174")

    // Enrolled classes
    val enrolledClasses = mutableStateListOf<ClassData>()

    // Select a class
    fun selectClass(classData: ClassData) {
        selectedClass.value = classData
    }

    // Add a class to enrolments
    fun enrollClass(classData: ClassData) {
        if (!enrolledClasses.any { it.id == classData.id }) {
            enrolledClasses.add(classData)
        }
    }

    // Remove a class from enrolments
    fun removeEnrollment(classData: ClassData) {
        enrolledClasses.removeAll { it.id == classData.id }
    }

    // Update student information
    fun updateStudentProfile(
        name: String,
        matric: String
    ) {
        studentName.value = name
        matricNumber.value = matric
    }

    // Check whether a class is already enrolled
    fun isEnrolled(classData: ClassData): Boolean {
        return enrolledClasses.any { it.id == classData.id }
    }
}
