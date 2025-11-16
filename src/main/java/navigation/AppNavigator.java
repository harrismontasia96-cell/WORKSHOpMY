package navigation;

public class AppNavigator {
    public static void goToFeed(Context ctx) {
        Intent i = new Intent(ctx, FeedScreen.class);
        ctx.startActivity(i);
    }

    public static void goToProfile(Context ctx) {
        Intent i = new Intent(ctx, ProfileScreen.class);
        ctx.startActivity(i);
    }
}

