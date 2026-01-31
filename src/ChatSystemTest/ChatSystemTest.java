package ChatSystemTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.TreeSet;

class ChatRoom{
    String name;
    Set<String> users;

    public String getName() {
        return name;
    }

    public ChatRoom(String name){
        this.name = name;
        users = new TreeSet<>();
    }

    public void addUser(String username){
        users.add(username);
    }

    public void removeUser(String username){
        if (users.contains(username)){
            users.remove(username);
        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append(name + "\n");
        if (users.isEmpty()){
            sb.append("EMPTY\n");
            return sb.toString();
        }

        else{
            for (String u : users){
                sb.append(u + "\n");
            }
            return sb.toString();
        }
    }

    public boolean hasUser(String username){
        return users.contains(username);
    }

    public int numUsers(){
        return users.size();
    }

}

class NoSuchRoomException extends Exception{
    public NoSuchRoomException(String roomName){
        System.out.println("Room " + roomName + " doesn't exist!");
    }
}

class NoSuchUserException extends Exception{
    public NoSuchUserException(String userName){
        System.out.println("User " + userName + " doesn't exist!");
    }
}

class ChatSystem{

    Set<String> users;
    TreeMap<String, ChatRoom> rooms;

    public ChatSystem(){
        rooms = new TreeMap<String, ChatRoom>();
        users = new TreeSet<>();
    }

    public void addRoom(String roomName){
        rooms.put(roomName, new ChatRoom(roomName));
    }

    public void removeRoom(String roomName){
        rooms.remove(roomName);
    }

    public ChatRoom getRoom(String roomName) throws NoSuchRoomException{
        if (rooms.get(roomName) != null){
            return rooms.get(roomName);
        }
        else{
            throw new NoSuchRoomException(roomName);
        }
    }

    public void register(String userName) {

        users.add(userName);

        Optional<ChatRoom> cr = rooms.values()
                .stream()
                .min(Comparator
                        .comparingInt(ChatRoom::numUsers)
                        .thenComparing(ChatRoom::getName));

        cr.ifPresent(room -> room.addUser(userName));
    }

    public void registerAndJoin(String userName, String roomName){
        users.add(userName);
        rooms.get(roomName).addUser(userName);
    }

    public void joinRoom(String userName, String roomName) throws NoSuchRoomException, NoSuchUserException{
        if (rooms.get(roomName) == null){
            throw new NoSuchRoomException(roomName);
        }
        else{
            if (users.contains(userName)){
                rooms.get(roomName).addUser(userName);
            }
            else{
                throw new NoSuchUserException(userName);
            }
        }
    }

    public void leaveRoom(String username, String roomName) throws NoSuchRoomException, NoSuchUserException {
            if (rooms.get(roomName) == null){
                throw new NoSuchRoomException(roomName);
            }
            else{
                if (users.contains(username)){
                    rooms.get(roomName).removeUser(username);
                }
                else{
                    throw new NoSuchUserException(username);
                }
            }
    }

    public void followFriend(String username, String friend_username) throws NoSuchUserException{
        if (!users.contains(username)){
            throw new NoSuchUserException(username);
        }
        if (!users.contains(friend_username)){
            throw new NoSuchUserException(friend_username);
        }
        else {
            for(ChatRoom cr : rooms.values()){
                if (cr.hasUser(friend_username)){
                    cr.addUser(username);
                }
            }
        }
    }

}


public class ChatSystemTest {

    public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException, NoSuchRoomException {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if ( k == 0 ) {
            ChatRoom cr = new ChatRoom(jin.next());
            int n = jin.nextInt();
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr.addUser(jin.next());
                if ( k == 1 ) cr.removeUser(jin.next());
                if ( k == 2 ) System.out.println(cr.hasUser(jin.next()));
            }
//            System.out.println("");
            System.out.println(cr.toString());
            n = jin.nextInt();
            if ( n == 0 ) return;
            ChatRoom cr2 = new ChatRoom(jin.next());
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr2.addUser(jin.next());
                if ( k == 1 ) cr2.removeUser(jin.next());
                if ( k == 2 ) cr2.hasUser(jin.next());
            }
            System.out.println(cr2.toString());
        }
        if ( k == 1 ) {
            ChatSystem cs = new ChatSystem();
            Method mts[] = cs.getClass().getMethods();
            while ( true ) {
                String cmd = jin.next();
                if ( cmd.equals("stop") ) break;
                if ( cmd.equals("print") ) {
                    System.out.println(cs.getRoom(jin.next())+"\n");continue;
                }
                for ( Method m : mts ) {
                    if ( m.getName().equals(cmd) ) {
                        String params[] = new String[m.getParameterTypes().length];
                        for ( int i = 0 ; i < params.length ; ++i ) params[i] = jin.next();
                        m.invoke(cs, (Object[]) params);
                    }
                }
            }
        }
    }

}
