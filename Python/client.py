import socket

client = socket.socket(socket.AF_INET,socket.SOCK_STREAM)
client.connect(("127.0.0.1",5000))
print("Connected to server. Type bye to exit.")

while True:
    msg = input("Client : ")
    client.send(msg.encode())
    if msg == "bye":
        break

    data = client.recv(1024).decode()
    if data == "bye" or data == "":
        print("Server left the chat")
        break
    print("Server :",data)

client.close()