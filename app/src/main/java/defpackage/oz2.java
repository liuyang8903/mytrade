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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class oz2 implements Iterable {
    private final ArrayList m = new ArrayList();
    private final Context n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        Intent q();
    }

    private oz2(Context context) {
        this.n = context;
    }

    public static oz2 i(Context context) {
        return new oz2(context);
    }

    public oz2 a(Intent intent) {
        this.m.add(intent);
        return this;
    }

    public oz2 d(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.n.getPackageManager());
        }
        if (component != null) {
            h(component);
        }
        a(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oz2 f(Activity activity) {
        Intent q = activity instanceof a ? ((a) activity).q() : null;
        if (q == null) {
            q = yr1.a(activity);
        }
        if (q != null) {
            ComponentName component = q.getComponent();
            if (component == null) {
                component = q.resolveActivity(this.n.getPackageManager());
            }
            h(component);
            a(q);
        }
        return this;
    }

    public oz2 h(ComponentName componentName) {
        int size = this.m.size();
        try {
            Intent b = yr1.b(this.n, componentName);
            while (b != null) {
                this.m.add(size, b);
                b = yr1.b(this.n, b.getComponent());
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

    public Intent k(int i) {
        return (Intent) this.m.get(i);
    }

    public int m() {
        return this.m.size();
    }

    public void n() {
        o(null);
    }

    public void o(Bundle bundle) {
        if (this.m.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.m.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (i80.k(this.n, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.n.startActivity(intent);
    }
}
