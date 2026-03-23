package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nm {
    private static d2 a;
    private static final ExecutorService b = Executors.newSingleThreadExecutor();

    public static wb a(int i) {
        return new kf0().b(Integer.valueOf(i));
    }

    public static wb b(ChatDialog chatDialog) {
        return new gd0(b).r(a).b(chatDialog);
    }

    public static wb c(ChatUser chatUser) {
        return new bw2(b).q(a).b(chatUser);
    }

    public static void d(d2 d2Var) {
        a = d2Var;
    }
}
