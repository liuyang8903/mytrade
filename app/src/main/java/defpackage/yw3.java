package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class yw3 {
    private final Map a = Collections.synchronizedMap(new z7());
    private int b = 0;
    private Bundle c;

    yw3() {
    }

    final kb1 c(String str, Class cls) {
        return (kb1) cls.cast(this.a.get(str));
    }

    final void d(String str, kb1 kb1Var) {
        if (this.a.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.a.put(str, kb1Var);
        if (this.b > 0) {
            new g34(Looper.getMainLooper()).post(new uu3(this, kb1Var, str));
        }
    }

    final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final void f(int i, int i2, Intent intent) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).e(i, i2, intent);
        }
    }

    final void g(Bundle bundle) {
        this.b = 1;
        this.c = bundle;
        for (Map.Entry entry : this.a.entrySet()) {
            ((kb1) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    final void h() {
        this.b = 5;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).g();
        }
    }

    final void i() {
        this.b = 3;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).h();
        }
    }

    final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((kb1) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    final void k() {
        this.b = 2;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).j();
        }
    }

    final void l() {
        this.b = 4;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((kb1) it.next()).k();
        }
    }
}
