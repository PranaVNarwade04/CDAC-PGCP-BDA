import pickle
import numpy as np
import pandas as pd
from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="Lab 3 Iris Classifier API")

with open("linear_model.pkl", "rb") as f:
    model = pickle.load(f)

class ModelInput(BaseModel):
    sepal_length: float
    sepal_width: float
    petal_length: float
    petal_width: float

@app.get("/")
def root():
    return {"status": "running", "artifact": "linear_model.pkl"}

@app.post("/predict")
def predict(data: ModelInput):
    df = pd.DataFrame([data.model_dump()])
    pred = model.predict(df)[0]
    return {"prediction": str(pred)}
