class AuthModule implements EventListener
{

    public void loginUser(String username)
    {
        System.out.println("\n--- AuthModule ініціює вхід ---");
        System.out.println("AuthModule: Користувач авторизувався.");
        EventManager.getInstance().notify("LOGIN", "Користувач " + username + " увійшов у систему");
    }

    public void logoutUser(String username)
    {
        System.out.println("\n--- AuthModule ініціює вихід ---");
        EventManager.getInstance().notify("LOGOUT", "Користувач " + username + " вийшов із системи");
    }

    public void triggerError()
    {
        System.out.println("\n--- AuthModule виявив порушення ---");
        EventManager.getInstance().notify("ERROR", "Спроба несанкціонованого доступу!");
    }

    @Override
    public void update(String eventType, String message)
    {
        System.out.println("[AuthModule Internal]: Отримав сигнал " + eventType);
    }
}