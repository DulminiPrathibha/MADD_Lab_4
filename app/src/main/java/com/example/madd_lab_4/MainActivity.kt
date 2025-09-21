package com.example.madd_lab_4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    
    private lateinit var recyclerView: RecyclerView
    private lateinit var etTodoInput: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnAddTodo: Button
    private lateinit var btnViewTodos: Button
    private lateinit var todoAdapter: TodoAdapter
    private val todoList = mutableListOf<Todo>()
    private var nextId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        initViews()
        setupRecyclerView()
        setupClickListeners()
        
        // Add some sample todos
        addSampleTodos()
    }
    
    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewTodos)
        etTodoInput = findViewById(R.id.etTodoInput)
        btnAdd = findViewById(R.id.btnAdd)
        btnAddTodo = findViewById(R.id.btnAddTodo)
        btnViewTodos = findViewById(R.id.btnViewTodos)
    }
    
    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(todoList) { position ->
            deleteTodo(position)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = todoAdapter
    }
    
    private fun setupClickListeners() {
        btnAdd.setOnClickListener {
            addTodo()
        }
        
        btnAddTodo.setOnClickListener {
            addTodo()
        }
        
        btnViewTodos.setOnClickListener {
            showTodos()
        }
    }
    
    private fun addTodo() {
        val todoText = etTodoInput.text.toString().trim()
        
        if (todoText.isEmpty()) {
            Toast.makeText(this, "Please enter a todo item", Toast.LENGTH_SHORT).show()
            return
        }
        
        val newTodo = Todo(nextId++, todoText)
        todoAdapter.addTodo(newTodo)
        etTodoInput.text.clear()
        
        Toast.makeText(this, "Todo added successfully", Toast.LENGTH_SHORT).show()
    }
    
    private fun deleteTodo(position: Int) {
        if (position >= 0 && position < todoList.size) {
            val todoText = todoList[position].text
            todoAdapter.removeTodo(position)
            Toast.makeText(this, "Deleted: $todoText", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun showTodos() {
        if (todoList.isEmpty()) {
            Toast.makeText(this, "No todos available", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Showing ${todoList.size} todos", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun addSampleTodos() {
        val sampleTodos = listOf(
            "Todo Item",
            "Todo Item",
            "Todo Item",
            "Todo Item",
            "Todo Item",
            "Todo Item"
        )
        
        sampleTodos.forEach { todoText ->
            val todo = Todo(nextId++, todoText)
            todoList.add(todo)
        }
        
        todoAdapter.notifyDataSetChanged()
    }
}