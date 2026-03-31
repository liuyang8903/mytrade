package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tf0 implements Executor {
    public static final tf0 m = new tf0("INSTANCE", 0);
    private static final /* synthetic */ tf0[] n;
    private static final /* synthetic */ ll0 o;

    static {
        tf0[] d = d();
        n = d;
        o = ml0.a(d);
    }

    private tf0(String str, int i) {
    }

    private static final /* synthetic */ tf0[] d() {
        return new tf0[]{m};
    }

    public static tf0 valueOf(String str) {
        return (tf0) Enum.valueOf(tf0.class, str);
    }

    public static tf0[] values() {
        return (tf0[]) n.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        k61.e(runnable, "command");
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
