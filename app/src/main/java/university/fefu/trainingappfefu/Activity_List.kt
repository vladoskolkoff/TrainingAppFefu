package university.fefu.trainingappfefu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class Activity_List(
    private val onActivityClick: (Activity_List_Obj.Activity) -> Unit
) : ListAdapter<Activity_List_Obj, RecyclerView.ViewHolder>(
    ActivityListItemDiffCallback()
) {

    companion object {
        private const val VIEW_TYPE_SECTION = 0
        private const val VIEW_TYPE_ACTIVITY = 1
    }

    override fun getItemViewType(position: Int): Int = when (getItem(position)) {
        is Activity_List_Obj.Section -> VIEW_TYPE_SECTION
        is Activity_List_Obj.Activity -> VIEW_TYPE_ACTIVITY
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_SECTION -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_section, parent, false)
                SectionViewHolder(view)
            }
            VIEW_TYPE_ACTIVITY -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_activity, parent, false)
                ActivityViewHolder(view, onActivityClick)
            }
            else -> throw IllegalArgumentException()
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is Activity_List_Obj.Section -> (holder as SectionViewHolder).bind(item)
            is Activity_List_Obj.Activity -> (holder as ActivityViewHolder).bind(item)
        }
    }

    class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.section_title)
        fun bind(item: Activity_List_Obj.Section) {
            title.text = item.title
        }
    }

    class ActivityViewHolder(itemView: View, val onClick: (Activity_List_Obj.Activity) -> Unit) : RecyclerView.ViewHolder(itemView) {
        private val distance: TextView = itemView.findViewById(R.id.activity_distance)
        private val duration: TextView = itemView.findViewById(R.id.activity_time)
        private val type: TextView = itemView.findViewById(R.id.activity_type)
        private val startDate: TextView = itemView.findViewById(R.id.activity_start_date)
        private val endDate: TextView = itemView.findViewById(R.id.activity_end_date)

        private var currentItem: Activity_List_Obj.Activity? = null

        init {
            itemView.setOnClickListener {
                currentItem?.let { onClick(it) }
            }
        }

        fun bind(item: Activity_List_Obj.Activity) {
            currentItem = item
            distance.text = item.distance
            duration.text = item.duration
            type.text = item.type.displayName

            val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
            startDate.text = dateFormat.format(item.startDate)
            endDate.text = dateFormat.format(item.endDate)
        }
    }

    class ActivityListItemDiffCallback : DiffUtil.ItemCallback<Activity_List_Obj>() {
        override fun areItemsTheSame(oldItem: Activity_List_Obj, newItem: Activity_List_Obj): Boolean {
            return if (oldItem is Activity_List_Obj.Activity && newItem is Activity_List_Obj.Activity) {
                oldItem.id == newItem.id
            } else oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Activity_List_Obj, newItem: Activity_List_Obj): Boolean {
            return oldItem == newItem
        }
    }
} 