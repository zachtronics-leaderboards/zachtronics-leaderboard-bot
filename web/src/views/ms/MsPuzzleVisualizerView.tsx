/*
 * Copyright (c) 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import { Box } from "@mui/material"
import { useParams } from "react-router-dom"
import { Visualizer } from "../../components/visualizer/Visualizer"
import MsScore from "../../model/ms/MsScore"
import { VisualizerColor } from "../../utils/VisualizerColor"
import useDocumentTitle from "../../utils/useDocumentTitle"

export default function MsPuzzleVisualizerView() {
    const puzzleId = useParams().puzzleId!
    useDocumentTitle("Molek-Syntez Leaderboard", `/ms/puzzle/${puzzleId}`)

    return (
        <Box
            sx={{
                padding: 4,
                width: "100%",
                height: "100%",
                display: "flex",
                flexDirection: "column",
                minHeight: 0,
                flexGrow: 1,
                flexShrink: 1,
            }}
        >
            <Visualizer<MsScore>
                url={`/ms/puzzle/${puzzleId}/records?includeFrontier=true`}
                config={{
                    key: "visualizerConfigMs",
                    default: { mode: "3D", x: { metric: "c", scale: "linear" }, y: { metric: "m", scale: "linear" }, z: { metric: "s", scale: "linear" } },
                }}
                filter={{ key: `visualizerFilterMs-${puzzleId}`, default: {} }}
                metrics={{
                    c: { name: "Cycles", get: (score) => score?.cycles },
                    m: { name: "Modules", get: (score) => score?.modules },
                    s: { name: "Symbols", get: (score) => score?.symbols },
                }}
                modifiers={{}}
                defaultColor={VisualizerColor.DEFAULT}
            />
        </Box>
    )
}
