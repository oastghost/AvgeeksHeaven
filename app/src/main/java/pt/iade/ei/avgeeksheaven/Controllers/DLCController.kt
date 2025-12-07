package pt.iade.ei.avgeeksheaven.Controllers

import pt.iade.ei.avgeeksheaven.Models.DLCItem
import pt.iade.ei.avgeeksheaven.R

class DLCController {

    // Now accepting gameId to filter the list manually
    fun GetListOfDLCs(gameId: Int, onResult: (List<DLCItem>) -> Unit) {
        val list = ArrayList<DLCItem>()

        // MSFS 2020 DLCs
        if (gameId == 1) {
            list.add(
                DLCItem(
                    itemname = "PMDG 737-800",
                    itemdesc = "Highly accurate flight model, custom ground services, comprehensive FMC, and detailed system depth.",
                    itemprice = 69.99,
                    itemimg = R.drawable.pmdg_738,
                    id = 1
                )
            )
            list.add(
                DLCItem(
                    itemname = "Fenix A320",
                    itemdesc = "Incredibly detailed custom systems simulation, bespoke electronic flight bag (EFB), and accurate fly-by-wire logic.",
                    itemprice = 59.99,
                    itemimg = R.drawable.fenix_a320,
                    id = 1
                )
            )
            list.add(
                DLCItem(
                    itemname = "Airbus A350",
                    itemdesc = "Full cabin model, advanced navigation systems, authentic Rolls-Royce Trent XWB engine sounds.",
                    itemprice = 89.99,
                    itemimg = R.drawable.airbus_a350,
                    id = 1
                )
            )
            list.add(
                DLCItem(
                    itemname = "MK-Studios LPPT Lisbon",
                    itemdesc = "High-resolution custom textures, detailed ground polys, custom jetways, PBR materials, and accurate night lighting.",
                    itemprice = 22.99,
                    itemimg = R.drawable.mkstudios_lppt,
                    id = 1
                )
            )
        }
        // DCS World DLCs
        else if (gameId == 2) {
            list.add(
                DLCItem(
                    itemname = "F-16C Viper",
                    itemdesc = "High-fidelity multirole module, deep systems modeling (radar, stores), interactive click pit, and comprehensive ordnance.",
                    itemprice = 59.99,
                    itemimg = R.drawable.dcs_f16c,
                    id = 2
                )
            )
            list.add(
                DLCItem(
                    itemname = "AH-64D Apache",
                    itemdesc = "Advanced Flight Dynamics (AFM), cooperative multicrew, TADS/PNVS systems, and Hellfire missile system.",
                    itemprice = 69.99,
                    itemimg = R.drawable.dcs_ah64d,
                    id = 2
                )
            )
            list.add(
                DLCItem(
                    itemname = "F/A-18C Hornet",
                    itemdesc = "Carrier-capable multirole fighter, detailed radar modes, INS navigation, and authentic carrier operations procedures.",
                    itemprice = 59.99,
                    itemimg = R.drawable.dcs_fa18c,
                    id = 2
                )
            )
            list.add(
                DLCItem(
                    itemname = "Syria Map",
                    itemdesc = "Detailed terrain covering Eastern Mediterranean (Syria, Lebanon, Palestine) with high-resolution satellite imagery.",
                    itemprice = 49.99,
                    itemimg = R.drawable.dcs_map_syria,
                    id = 2
                )
            )
            list.add(
                DLCItem(
                    itemname = "Persian Gulf Map",
                    itemdesc = "Vast map centered on the Strait of Hormuz, includes parts of Iran and UAE, with custom coastal line details.",
                    itemprice = 49.99,
                    itemimg = R.drawable.dcs_map_persian,
                    id = 2
                )
            )
        }
        // MSFS 2024 DLCs
        else if (gameId == 3) {
            list.add(
                DLCItem(
                    itemname = "iniBuilds A340-300",
                    itemdesc = "Signature quality, fully custom FMS, accurate fuel and weight management, and advanced VNAV/LNAV capabilities.",
                    itemprice = 74.99,
                    itemimg = R.drawable.inibuilds_a340,
                    id = 3
                )
            )
            list.add(
                DLCItem(
                    itemname = "iniBuilds FACT (Cape Town)",
                    itemdesc = "Highly optimized performance, PBR texturing, detailed apron objects, and custom realistic terminal modeling.",
                    itemprice = 23.99,
                    itemimg = R.drawable.inibuilds_fact,
                    id = 3
                )
            )
            list.add(
                DLCItem(
                    itemname = "São Paulo Guarulhos (SBGR)",
                    itemdesc = "High-resolution scenery for Brazil's busiest airport, custom taxi signs, accurate elevation profiles, and dynamic jetways.",
                    itemprice = 26.99,
                    itemimg = R.drawable.sbgr_guarulhos,
                    id = 3
                )
            )
            list.add(
                DLCItem(
                    itemname = "Search & Rescue Mission Pack",
                    itemdesc = "Native MSFS 2024 career pack with structured scenarios (mountain, maritime, MEDEVAC) requiring low-level flight skills.",
                    itemprice = 19.99,
                    itemimg = R.drawable.sar_mission_pack,
                    id = 3
                )
            )
        }

        onResult(list)
    }
}