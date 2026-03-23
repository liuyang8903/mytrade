package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ln2 implements Iterable {
    private final ArrayList m = new ArrayList();
    private final Context n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        Intent q();
    }

    private ln2(Context context) {
        this.n = context;
    }

    public static ln2 k(Context context) {
        return new ln2(context);
    }

    public ln2 d(Intent intent) {
        this.m.add(intent);
        return this;
    }

    public ln2 f(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.n.getPackageManager());
        }
        if (component != null) {
            i(component);
        }
        d(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ln2 h(Activity activity) {
        Intent q = activity instanceof a ? ((a) activity).q() : null;
        if (q == null) {
            q = ql1.a(activity);
        }
        if (q != null) {
            ComponentName component = q.getComponent();
            if (component == null) {
                component = q.resolveActivity(this.n.getPackageManager());
            }
            i(component);
            d(q);
        }
        return this;
    }

    public ln2 i(ComponentName componentName) {
        int size = this.m.size();
        try {
            Intent b = ql1.b(this.n, componentName);
            while (b != null) {
                this.m.add(size, b);
                b = ql1.b(this.n, b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.m.iterator();
    }

    public Intent l(int i) {
        return (Intent) this.m.get(i);
    }

    public int m() {
        return this.m.size();
    }

    public void o() {
        p(null);
    }

    public void p(Bundle bundle) {
        if (this.m.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.m.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (c70.m(this.n, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.n.startActivity(intent);
    }
}
