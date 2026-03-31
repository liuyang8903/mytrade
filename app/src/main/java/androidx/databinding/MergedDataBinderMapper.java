package androidx.databinding;

import android.util.Log;
import android.view.View;
import defpackage.mb0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MergedDataBinderMapper extends mb0 {
    private Set a = new HashSet();
    private List b = new CopyOnWriteArrayList();
    private List c = new CopyOnWriteArrayList();

    private boolean e() {
        boolean z = false;
        for (String str : this.c) {
            try {
                Class<?> cls = Class.forName(str);
                if (mb0.class.isAssignableFrom(cls)) {
                    d((mb0) cls.newInstance());
                    this.c.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e);
            } catch (InstantiationException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            }
        }
        return z;
    }

    @Override // defpackage.mb0
    public k b(DataBindingComponent dataBindingComponent, View view, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            k b = ((mb0) it.next()).b(dataBindingComponent, view, i);
            if (b != null) {
                return b;
            }
        }
        if (e()) {
            return b(dataBindingComponent, view, i);
        }
        return null;
    }

    @Override // defpackage.mb0
    public k c(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            k c = ((mb0) it.next()).c(dataBindingComponent, viewArr, i);
            if (c != null) {
                return c;
            }
        }
        if (e()) {
            return c(dataBindingComponent, viewArr, i);
        }
        return null;
    }

    public void d(mb0 mb0Var) {
        if (this.a.add(mb0Var.getClass())) {
            this.b.add(mb0Var);
            Iterator it = mb0Var.a().iterator();
            while (it.hasNext()) {
                d((mb0) it.next());
            }
        }
    }
}
