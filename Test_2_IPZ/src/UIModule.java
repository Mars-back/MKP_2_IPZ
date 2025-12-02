class UIModule implements EventListener
{
    @Override
    public void update(String eventType, String message)
    {
        if ("LOGIN".equals(eventType))
        {
            System.out.println("[UserInterface]: Ласкаво просимо! (" + message + ")");
        }
        else if ("ERROR".equals(eventType))
        {
            System.out.println("[UserInterface]: УВАГА! Виникла помилка. (" + message + ")");
        }
        else
        {
            System.out.println("[UserInterface]: Отримано сповіщення: " + message);
        }
    }
}