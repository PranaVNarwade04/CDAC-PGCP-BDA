import socket

server = socket.socket(socket.AF_INET,socket.SOCK_STREAM)
server.bind(("127.0.0.1",5000))
server.listen(1)
print("Server waiting for connection...")

conn,addr = server.accept()
print("Connected by",addr)

while True:
    data = conn.recv(1024).decode()
    if data == "bye" or data == "":
        print("Client left the chat")
        break
    print("Client :",data)

    msg = input("Server : ")
    conn.send(msg.encode())
    if msg == "bye":
        break

conn.close()
server.close()