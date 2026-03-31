package defpackage;

import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class dd1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(cd1 cd1Var);

        void b(cd1 cd1Var, Object obj);

        cd1 c(int i, Bundle bundle);
    }

    public static dd1 b(ob1 ob1Var) {
        return new ed1(ob1Var, ((yb3) ob1Var).r());
    }

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract cd1 c(int i, Bundle bundle, a aVar);

    public abstract void d();
}
