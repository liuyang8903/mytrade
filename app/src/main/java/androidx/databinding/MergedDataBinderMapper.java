package androidx.databinding;

import android.util.Log;
import android.view.View;
import defpackage.v90;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MergedDataBinderMapper extends v90 {
    private Set a = new HashSet();
    private List b = new CopyOnWriteArrayList();
    private List c = new CopyOnWriteArrayList();

    private boolean e() {
        boolean z = false;
        for (String str : this.c) {
            try {
                Class<?> cls = Class.forName(str);
                if (v90.class.isAssignableFrom(cls)) {
                    d((v90) cls.newInstance());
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

    @Override // defpackage.v90
    public k b(DataBindingComponent dataBindingComponent, View view, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            k b = ((v90) it.next()).b(dataBindingComponent, view, i);
            if (b != null) {
                return b;
            }
        }
        if (e()) {
            return b(dataBindingComponent, view, i);
        }
        return null;
    }

    @Override // defpackage.v90
    public k c(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            k c = ((v90) it.next()).c(dataBindingComponent, viewArr, i);
            if (c != null) {
                return c;
            }
        }
        if (e()) {
            return c(dataBindingComponent, viewArr, i);
        }
        return null;
    }

    public void d(v90 v90Var) {
        if (this.a.add(v90Var.getClass())) {
            this.b.add(v90Var);
            Iterator it = v90Var.a().iterator();
            while (it.hasNext()) {
                d((v90) it.next());
            }
        }
    }
}
