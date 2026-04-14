package com.example.yinzcamtest.view.adapter.viewholder

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.yinzcamtest.R
import com.example.yinzcamtest.databinding.ItemScheduleBinding
import com.example.yinzcamtest.model.Game
import com.example.yinzcamtest.model.Team
import java.text.SimpleDateFormat
import java.util.Locale

class ScheduleViewHolder(
    val binding: ItemScheduleBinding
): RecyclerView.ViewHolder(binding.root) {

    private val dateFormatter = SimpleDateFormat("E, MMM DD", Locale.getDefault())

    fun bind(
        game: Game,
        team: Team
    ) {
        binding.apply {
            if (game.type == "B") {
                detailsContainer.visibility = View.GONE
                bye.visibility = View.VISIBLE
                return
            }

            detailsContainer.visibility = View.VISIBLE
            bye.visibility = View.GONE

            teamName.text = team.name
            opponentName.text = game.opponent.name

            if (game.result.isEmpty()) {
                resultTba.visibility = View.VISIBLE
                opponentResultTba.visibility = View.VISIBLE

                result.visibility = View.INVISIBLE
                opponentResult.visibility = View.INVISIBLE
            } else {
                resultTba.visibility = View.GONE
                opponentResultTba.visibility = View.GONE

                result.visibility = View.VISIBLE
                opponentResult.visibility = View.VISIBLE

                if (game.isHome) {
                    result.text = game.homeScore
                    opponentResult.text = game.awayScore
                } else {
                    result.text = game.awayScore
                    opponentResult.text = game.homeScore
                }
            }

            val parsedDate = SimpleDateFormat("yyyy-MM-DD", Locale.getDefault()).parse(game.date.numeric)

            parsedDate?.let {
                date.text = dateFormatter.format(parsedDate)
            }

            time.text = game.date.time

            if (!game.tv.isEmpty()) {
                tv.text = game.tv
            }

            week.text = game.week

            location.text = if (game.isHome) {
                root.context.getText(R.string.home_location)
            } else {
                root.context.getText(R.string.not_home_location)
            }

            Glide.with(root.context)
                .load(getTeamLogoUrl(team.triCode))
                .error(R.drawable.nfl_logo)
                .into(teamLogo)

            Glide.with(root.context)
                .load(getTeamLogoUrl(game.opponent.triCode))
                .error(R.drawable.nfl_logo)
                .into(opponentLogo)
        }
    }

    private fun getTeamLogoUrl(triCode: String) : String {
        return binding.root.context.getString(R.string.base_url, triCode.lowercase())
    }
}