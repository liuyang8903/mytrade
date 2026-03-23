package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u3 {
    private final Map a = new HashMap();
    final Map b = new HashMap();
    private final Map c = new HashMap();
    ArrayList d = new ArrayList();
    final transient Map e = new HashMap();
    final Map f = new HashMap();
    final Bundle g = new Bundle();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements l {
        final /* synthetic */ String m;
        final /* synthetic */ h3 n;
        final /* synthetic */ j3 o;

        a(String str, h3 h3Var, j3 j3Var) {
            this.m = str;
            this.n = h3Var;
            this.o = j3Var;
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            if (!i.a.ON_START.equals(aVar)) {
                if (i.a.ON_STOP.equals(aVar)) {
                    u3.this.e.remove(this.m);
                    return;
                } else {
                    if (i.a.ON_DESTROY.equals(aVar)) {
                        u3.this.l(this.m);
                        return;
                    }
                    return;
                }
            }
            u3.this.e.put(this.m, new d(this.n, this.o));
            if (u3.this.f.containsKey(this.m)) {
                Object obj = u3.this.f.get(this.m);
                u3.this.f.remove(this.m);
                this.n.a(obj);
            }
            ActivityResult activityResult = (ActivityResult) u3.this.g.getParcelable(this.m);
            if (activityResult != null) {
                u3.this.g.remove(this.m);
                this.n.a(this.o.c(activityResult.b(), activityResult.a()));
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends t3 {
        final /* synthetic */ String a;
        final /* synthetic */ j3 b;

        b(String str, j3 j3Var) {
            this.a = str;
            this.b = j3Var;
        }

        @Override // defpackage.t3
        public void b(Object obj, f3 f3Var) {
            Integer num = (Integer) u3.this.b.get(this.a);
            if (num != null) {
                u3.this.d.add(this.a);
                try {
                    u3.this.f(num.intValue(), this.b, obj, f3Var);
                    return;
                } catch (Exception e) {
                    u3.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // defpackage.t3
        public void c() {
            u3.this.l(this.a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends t3 {
        final /* synthetic */ String a;
        final /* synthetic */ j3 b;

        c(String str, j3 j3Var) {
            this.a = str;
            this.b = j3Var;
        }

        @Override // defpackage.t3
        public void b(Object obj, f3 f3Var) {
            Integer num = (Integer) u3.this.b.get(this.a);
            if (num != null) {
                u3.this.d.add(this.a);
                try {
                    u3.this.f(num.intValue(), this.b, obj, f3Var);
                    return;
                } catch (Exception e) {
                    u3.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // defpackage.t3
        public void c() {
            u3.this.l(this.a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d {
        final h3 a;
        final j3 b;

        d(h3 h3Var, j3 j3Var) {
            this.a = h3Var;
            this.b = j3Var;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e {
        final i a;
        private final ArrayList b = new ArrayList();

        e(i iVar) {
            this.a = iVar;
        }

        void a(l lVar) {
            this.a.a(lVar);
            this.b.add(lVar);
        }

        void b() {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.a.d((l) obj);
            }
            this.b.clear();
        }
    }

    private void a(int i, String str) {
        this.a.put(Integer.valueOf(i), str);
        this.b.put(str, Integer.valueOf(i));
    }

    private void d(String str, int i, Intent intent, d dVar) {
        if (dVar == null || dVar.a == null || !this.d.contains(str)) {
            this.f.remove(str);
            this.g.putParcelable(str, new ActivityResult(i, intent));
        } else {
            dVar.a.a(dVar.b.c(i, intent));
            this.d.remove(str);
        }
    }

    private int e() {
        int c2 = x22.m.c(2147418112);
        while (true) {
            int i = c2 + 65536;
            if (!this.a.containsKey(Integer.valueOf(i))) {
                return i;
            }
            c2 = x22.m.c(2147418112);
        }
    }

    private void k(String str) {
        if (((Integer) this.b.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        d(str, i2, intent, (d) this.e.get(str));
        return true;
    }

    public final boolean c(int i, Object obj) {
        h3 h3Var;
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.e.get(str);
        if (dVar == null || (h3Var = dVar.a) == null) {
            this.g.remove(str);
            this.f.put(str, obj);
            return true;
        }
        if (!this.d.remove(str)) {
            return true;
        }
        h3Var.a(obj);
        return true;
    }

    public abstract void f(int i, j3 j3Var, Object obj, f3 f3Var);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.b.containsKey(str)) {
                Integer num = (Integer) this.b.remove(str);
                if (!this.g.containsKey(str)) {
                    this.a.remove(num);
                }
            }
            a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.g.clone());
    }

    public final t3 i(String str, j3 j3Var, h3 h3Var) {
        k(str);
        this.e.put(str, new d(h3Var, j3Var));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            h3Var.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.g.getParcelable(str);
        if (activityResult != null) {
            this.g.remove(str);
            h3Var.a(j3Var.c(activityResult.b(), activityResult.a()));
        }
        return new c(str, j3Var);
    }

    public final t3 j(String str, p61 p61Var, j3 j3Var, h3 h3Var) {
        i E = p61Var.E();
        if (E.b().b(i.b.p)) {
            throw new IllegalStateException("LifecycleOwner " + p61Var + " is attempting to register while current state is " + E.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        k(str);
        e eVar = (e) this.c.get(str);
        if (eVar == null) {
            eVar = new e(E);
        }
        eVar.a(new a(str, h3Var, j3Var));
        this.c.put(str, eVar);
        return new b(str, j3Var);
    }

    final void l(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.g.getParcelable(str));
            this.g.remove(str);
        }
        e eVar = (e) this.c.get(str);
        if (eVar != null) {
            eVar.b();
            this.c.remove(str);
        }
    }
}
