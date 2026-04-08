# Spotify Artist Collaboration Explorer

A Java-based tool that visualizes Spotify artist collaborations and finds connection paths between artists using graph traversal.

## Overview
This project explores the collaboration network between artists on Spotify. It uses real-world collaboration data to model relationships as a graph and allows users to interactively explore connections between artists.

The dataset was sourced from Kaggle’s Spotify Artist Feature Collaboration Network and cleaned using Python and SQL before being integrated into the Java application.

## Features
- 🔗 Find connections between artists at different degrees
- 🧭 Compute shortest paths between two artists using BFS
- 📊 Visualize collaboration networks through a GUI
- ⚡ Real-time interaction with artist relationships

## Tech Stack
- Java (Swing GUI)
- Breadth-First Search (BFS)
- Python & SQL (data cleaning)
- Kaggle dataset (Spotify collaboration network)

## How It Works
The collaboration network is modeled as a graph:
- Nodes = Artists  
- Edges = Collaborations  

The program uses a breadth-first search algorithm to:
- Traverse artist connections
- Compute shortest paths between artists
- Display levels of connection

## Getting Started

### Run Locally
1. Download the project files  
2. Open in IntelliJ  
3. Run `Main.java`  

## Usage

### 1. Single Artist Connections
- Enter an artist name  
- Enter a connection level (e.g., 1, 2, 3)  
- View all artists within that degree of separation  

### 2. Shortest Path Between Artists
- Input two artists in this format:  
  ```
  Artist1, Artist2
  ```
- The program displays the shortest collaboration path between them  

## Example
- Input: `Taylor Swift, Adele`  
- Output: A visual path showing intermediate collaborators between the two artists  
