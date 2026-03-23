package defpackage;

import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a81 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(z71 z71Var);

        void b(z71 z71Var, Object obj);

        z71 c(int i, Bundle bundle);
    }

    public static a81 b(p61 p61Var) {
        return new b81(p61Var, ((gy2) p61Var).r());
    }

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract z71 c(int i, Bundle bundle, a aVar);

    public abstract void d();
}
