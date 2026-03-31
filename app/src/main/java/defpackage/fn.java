package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fn {
    private static e2 a;
    private static final ExecutorService b = Executors.newSingleThreadExecutor();

    public static ac a(int i) {
        return new qh0().b(Integer.valueOf(i));
    }

    public static ac b(ChatDialog chatDialog) {
        return new if0(b).r(a).b(chatDialog);
    }

    public static ac c(ChatUser chatUser) {
        return new r93(b).q(a).b(chatUser);
    }

    public static void d(e2 e2Var) {
        a = e2Var;
    }
}
