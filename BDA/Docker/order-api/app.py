from fastapi import FastAPI
from datetime import datetime

app = FastAPI()
# Changed the global array name to 'orders_list' to avoid naming conflicts
orders_list = []

def line():
    print("_" * 80)

@app.get("/")
def home():
    line()
    return "---------------------------WELCOME TO JURASIC PARK-----------------------------------------"

@app.get("/orders")
def get_orders(): # Changed function name to 'get_orders'
    line()
    return {
        "orders": orders_list
    }

@app.post("/post")
def create_orders(order_id: int, product: str, quantity: int):
    order = {
        "order_id": order_id,
        "product": product,
        "quantity": quantity,
        "created_at": str(datetime.now())
    }

    orders_list.append(order) # Appending to our safe variable name
    
    return {
        "message": "Order created successfully",
        "order": order # Fixed the broken dictionary string format here
    }

