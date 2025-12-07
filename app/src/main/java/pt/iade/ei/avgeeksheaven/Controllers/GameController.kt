package pt.iade.ei.avgeeksheaven.Controllers

import pt.iade.ei.avgeeksheaven.Models.*
import pt.iade.ei.avgeeksheaven.R

class GameController {

    fun GetListOfGames(onResult: (List<GameItem>) -> Unit) {
        val list = ArrayList<GameItem>()

        list.add(
            GameItem(
                gamename = "Microsoft Flight Simulator 2020",
                gamedesc = "The new generation of the most beloved flight simulator: Microsoft Flight Simulator X. This is what Nathan Campos's favourite student (Muhammad Sacoor) spends his time on instead of working on projects..",
                gameimg = R.drawable.msfs_2020_cover,
                id = 1
            )
        )

        list.add(
            GameItem(
                gamename = "Digital Combat Simulator World World",
                gamedesc = "Digital Combat Simulator World (DCS World) is a free-to-play digital battlefield game.",
                gameimg = R.drawable.dcs_cover,
                id = 2
            )
        )

        list.add(
            GameItem(
                gamename = "Microsoft Flight Simulator 2024",
                gamedesc = "Designed to take advantage of the latest technologies in simulation, cloud, and machine learning. In reality? It is a stuttery mess full of bugs, you are better off in Microsoft Flight Simulator 2020",
                gameimg = R.drawable.msfs_2024_cover,
                id = 3
            )
        )

        onResult(list)
    }
}