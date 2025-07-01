package university.fefu.trainingappfefu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import university.fefu.trainingappfefu.databinding.FragmentHistoryBinding

abstract class Activity_List_Fragment : Fragment() {
    protected var _binding: FragmentHistoryBinding? = null
    protected val binding get() = _binding!!

    protected var activityListAdapter: Activity_List? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    protected fun setupRecyclerView() {
        activityListAdapter = Activity_List() { activity ->
            navigateToActivityDetails(activity)
        }
        binding.activityRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.activityRecyclerView.adapter = activityListAdapter
    }

    protected fun navigateToActivityDetails(activity: Activity_List_Obj.Activity) {
        val fragment = Activity_Details_Fragment()
        fragment.arguments = Bundle().apply {
            putInt("activityId", activity.id)
        }
        requireActivity().supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    abstract fun updateActivityList(items: List<Activity_List_Obj>)

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
} 