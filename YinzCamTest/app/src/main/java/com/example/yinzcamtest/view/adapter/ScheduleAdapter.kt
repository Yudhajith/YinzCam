package com.example.yinzcamtest.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.yinzcamtest.databinding.ItemScheduleBinding
import com.example.yinzcamtest.model.Game
import com.example.yinzcamtest.model.Team
import com.example.yinzcamtest.view.adapter.viewholder.ScheduleViewHolder

class ScheduleAdapter : ListAdapter<Game, ScheduleViewHolder>(ScheduleDiffUtil) {

    private lateinit var team: Team

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ScheduleViewHolder {
        return ScheduleViewHolder(
            ItemScheduleBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: ScheduleViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position), team)
    }

    fun setTeam(team: Team) {
        this.team = team
    }

    companion object {
        object ScheduleDiffUtil : DiffUtil.ItemCallback<Game>() {
            override fun areContentsTheSame(p0: Game, p1: Game): Boolean {
                return areItemsTheSame(p0, p1)
            }

            override fun areItemsTheSame(p0: Game, p1: Game): Boolean {
                return p0 == p1
            }
        }
    }
}