package university.fefu.trainingappfefu

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import university.fefu.trainingappfefu.databinding.FragmentNewActivityBinding
import university.fefu.trainingappfefu.data.ActivityDao
import university.fefu.trainingappfefu.data.ActivityEntity
import university.fefu.trainingappfefu.data.ActivityType
import java.util.Date
import kotlin.random.Random
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Make_New_Activity_Fragment : Fragment() {
    private var _binding: FragmentNewActivityBinding? = null
    private val binding get() = _binding!!

    private lateinit var activityTypeAdapter: Activity_Type
    private var selectedActivityType: ActivityType? = null
    private lateinit var activityDao: ActivityDao

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNewActivityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        activityDao = (requireActivity().application as Activity_App).database.activityDao()

        val activityTypes = ActivityType.values().map { it.displayName }
        activityTypeAdapter = Activity_Type(activityTypes) { selectedTypeString ->
            selectedActivityType = ActivityType.values().find { it.displayName == selectedTypeString }
            val position = activityTypes.indexOf(selectedTypeString)
            activityTypeAdapter.setSelected(position)
        }

        binding.activityTypeRecyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.activityTypeRecyclerView.adapter = activityTypeAdapter

        binding.startButton.setOnClickListener {
            selectedActivityType?.let { type ->
                val random = Random(System.currentTimeMillis())
                val startDate = Date()
                val durationMillis = random.nextLong(600000, 3600000)
                val endDate = Date(startDate.time + durationMillis)
                val distance = random.nextFloat() * 10

                lifecycleScope.launch(Dispatchers.IO) {

                    val userId = requireContext()
                        .getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                        .getInt("user_id", -1)

                    if (userId == -1) {
                        launch(Dispatchers.Main) {
                        }
                        return@launch
                    }

                    val newActivity = ActivityEntity(
                        id = 0,
                        userId = userId,
                        type = type,
                        startDate = startDate,
                        endDate = endDate,
                        distance = distance,
                        durationMillis = durationMillis,
                        coordinates = emptyList()
                    )
                    activityDao.insertActivity(newActivity)
                }

                val fragment = In_Active_Activity_Fragment()
                fragment.arguments = Bundle().apply {
                    putString("activityType", type.displayName)
                    putFloat("distance", distance)
                    putLong("durationMillis", durationMillis)
                }
                parentFragmentManager.beginTransaction()
                    .setReorderingAllowed(true)
                    .hide(this)
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            } ?: run {
            }
        }
    }
    override fun onResume() {
        super.onResume()
        Log.d("FAB_DEBUG", "onResume NewActivityFragment")
        (activity as? Main_Activity)?.binding?.fabNewActivity?.hide()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 