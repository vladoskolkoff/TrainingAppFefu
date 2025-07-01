package university.fefu.trainingappfefu

import university.fefu.trainingappfefu.data.ActivityType
import java.util.Date

sealed class Activity_List_Obj {
    data class Activity(
        val id: Int,
        val type: ActivityType,
        val startDate: Date,
        val endDate: Date,
        val distance: String,
        val duration: String
    ) : Activity_List_Obj()

    data class Section(val title: String) : Activity_List_Obj()
} 