import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class EventManager
{
    private static EventManager instance;
    private Map<String, List<EventListener>> listeners = new HashMap<>();

    private EventManager(String... operations)
    {
        for (String operation : operations)
        {
            this.listeners.put(operation, new ArrayList<>());
        }
    }

    public static EventManager getInstance()
    {
        if (instance == null)
        {
            instance = new EventManager("LOGIN", "LOGOUT", "ERROR");
        }
        return instance;
    }

    public void subscribe(String eventType, EventListener listener)
    {
        List<EventListener> users = listeners.get(eventType);
        if (users != null)
        {
            users.add(listener);
        }
    }

    public void unsubscribe(String eventType, EventListener listener)
    {
        List<EventListener> users = listeners.get(eventType);
        if (users != null)
        {
            users.remove(listener);
        }
    }

    public void notify(String eventType, String message)
    {
        List<EventListener> users = listeners.get(eventType);
        if (users != null)
        {
            for (EventListener listener : users)
            {
                listener.update(eventType, message);
            }
        }
    }
}