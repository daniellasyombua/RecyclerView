package com.daniella.recyclerviews

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class PostsRvAdapter(val posts: List<Post>) : RecyclerView.Adapter<PostsViewHolder>() {

    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostsViewHolder {
//Inflate from .xml
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.post_list_item1, parent, false)
        return PostsViewHolder(itemView)
    }

    override fun getItemCount(): Int {
        return posts.size
    }

    override fun onBindViewHolder(holder: PostsViewHolder, position: Int) {
        val currentPost = posts[position]

//Row and item at current positions are bound

        holder.tvTitle.text = currentPost.title
        holder.tvBody.text = currentPost.body
        holder.tvUserId.text = "User ID: ${currentPost.userId}"

//        or
//        holder.tvUserId.text = currentPost.userId.toString()

    }
}


class PostsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tvTitle = itemView.findViewById<TextView>(R.id.tvTitle)
    val tvBody = itemView.findViewById<TextView>(R.id.tvBody)
    val tvUserId = itemView.findViewById<TextView>(R.id.tvUserId)
}
