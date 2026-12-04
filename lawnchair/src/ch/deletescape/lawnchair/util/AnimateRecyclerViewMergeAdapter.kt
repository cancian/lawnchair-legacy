/*
 *     This file is part of Lawnchair Launcher.
 *
 *     Lawnchair Launcher is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     Lawnchair Launcher is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU General Public License for more details.
 *
 *     You should have received a copy of the GNU General Public License
 *     along with Lawnchair Launcher.  If not, see <https://www.gnu.org/licenses/>.
 */

package ch.deletescape.lawnchair.util

import android.support.v7.widget.RecyclerView
import android.view.View
import android.view.ViewGroup

open class AnimateRecyclerViewMergeAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private class EmptyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    open fun addAdapter(index: Int, adapter: RecyclerView.Adapter<*>) {
        // No-op: RecyclerViewMergeAdapter removed for lean build
    }

    open fun removeAdapter(index: Int) {
        // No-op: RecyclerViewMergeAdapter removed for lean build
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return EmptyViewHolder(View(parent.context))
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        // No-op
    }

    override fun getItemCount(): Int = 0
}