import city_elements.CityClass;

public class InputController
{
    private CityClass city;

    public InputController()
    {
        System.out.println("InputController initialized");

        city = new CityClass();
    }

    public void onNewGameClicked()
    {
        System.out.println("New Game Started");
    }

    public void onLoadGameClicked()
    {
        System.out.println("Loading Game");
    }
}
