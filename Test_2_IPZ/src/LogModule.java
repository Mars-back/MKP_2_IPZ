class LogModule implements EventListener
{
    @Override
    public void update(String eventType, String message)
    {
        System.out.println("[LogModule]: Записано в лог подію '" + eventType + "': " + message);
    }
}