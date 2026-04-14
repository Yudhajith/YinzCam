package com.example.yinzcamtest.view

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.yinzcamtest.databinding.FragmentScheduleBinding
import com.example.yinzcamtest.view.adapter.ScheduleAdapter
import com.example.yinzcamtest.viewmodel.ScheduleViewModel
import com.example.yinzcamtest.viewmodel.ScheduleViewModel.ViewState.Failure
import com.example.yinzcamtest.viewmodel.ScheduleViewModel.ViewState.Loading
import com.example.yinzcamtest.viewmodel.ScheduleViewModel.ViewState.Success
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ScheduleFragment : Fragment() {

    companion object {
        fun newInstance() = ScheduleFragment()
    }

    private val viewModel: ScheduleViewModel by viewModels()

    private lateinit var binding: FragmentScheduleBinding

    private lateinit var scheduleAdapter: ScheduleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = FragmentScheduleBinding.inflate(layoutInflater)

        viewModel.getScheduleResponse()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        scheduleAdapter = ScheduleAdapter()
        binding.scheduleList.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = scheduleAdapter
        }

        lifecycleScope.launch(context = Dispatchers.Main) {
            viewModel.scheduleData.collectLatest { viewState ->
                binding.apply {
                    when(viewState) {
                        is Loading -> {
                            loadingBar.visibility = View.VISIBLE
                            scheduleContainer.visibility = View.GONE
                            errorMessage.visibility = View.GONE
                        }
                        is Failure -> {
                            loadingBar.visibility = View.GONE
                            scheduleContainer.visibility = View.GONE
                            errorMessage.apply {
                                visibility = View.VISIBLE
                                text = viewState.errorMessage
                            }
                        }
                        is Success -> {
                            var count = 0

                            scheduleAdapter.apply {
                                setTeam(viewState.response.team)
                                submitList(viewState.response.gameSectionInfo[count].gameList)
                            }

                            seasonText.apply {
                                text = viewState.response.gameSectionInfo[count].heading

                                setOnClickListener {
                                    if (count == viewState.response.gameSectionInfo.size - 1) {
                                        count = 0
                                    } else {
                                        count++
                                    }

                                    text = viewState.response.gameSectionInfo[count].heading
                                    scheduleAdapter.apply {
                                        submitList(viewState.response.gameSectionInfo[count].gameList)
                                    }
                                }
                            }

                            scheduleContainer.visibility = View.VISIBLE

                            errorMessage.visibility = View.GONE
                            loadingBar.visibility = View.GONE

                        }
                    }
                }

            }
        }

        return binding.root
    }
}