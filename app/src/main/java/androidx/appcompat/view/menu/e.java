package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import defpackage.c70;
import defpackage.o2;
import defpackage.zj2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class e implements zj2 {
    private static final int[] M = {1, 4, 5, 3, 2, 0};
    Drawable A;
    View B;
    private g J;
    private boolean L;
    private final Context m;
    private final Resources n;
    private boolean o;
    private boolean p;
    private a q;
    private ContextMenu.ContextMenuInfo y;
    CharSequence z;
    private int x = 0;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private boolean F = false;
    private boolean G = false;
    private ArrayList H = new ArrayList();
    private CopyOnWriteArrayList I = new CopyOnWriteArrayList();
    private boolean K = false;
    private ArrayList r = new ArrayList();
    private ArrayList s = new ArrayList();
    private boolean t = true;
    private ArrayList u = new ArrayList();
    private ArrayList v = new ArrayList();
    private boolean w = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        this.m = context;
        this.n = context.getResources();
        g0(true);
    }

    private static int D(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = M;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void Q(int i, boolean z) {
        if (i < 0 || i >= this.r.size()) {
            return;
        }
        this.r.remove(i);
        if (z) {
            N(true);
        }
    }

    private void b0(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources E = E();
        if (view != null) {
            this.B = view;
            this.z = null;
            this.A = null;
        } else {
            if (i > 0) {
                this.z = E.getText(i);
            } else if (charSequence != null) {
                this.z = charSequence;
            }
            if (i2 > 0) {
                this.A = c70.e(w(), i2);
            } else if (drawable != null) {
                this.A = drawable;
            }
            this.B = null;
        }
        N(false);
    }

    private g g(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new g(this, i, i2, i3, i4, charSequence, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (defpackage.px2.l(android.view.ViewConfiguration.get(r2.m), r2.m) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.n
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.m
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.m
            boolean r3 = defpackage.px2.l(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.p = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.g0(boolean):void");
    }

    private void i(boolean z) {
        if (this.I.isEmpty()) {
            return;
        }
        i0();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.I.remove(weakReference);
            } else {
                jVar.c(z);
            }
        }
        h0();
    }

    private void j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.I.isEmpty()) {
            return;
        }
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.I.remove(weakReference);
            } else {
                int id = jVar.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    jVar.j(parcelable);
                }
            }
        }
    }

    private void k(Bundle bundle) {
        Parcelable m;
        if (this.I.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.I.remove(weakReference);
            } else {
                int id = jVar.getId();
                if (id > 0 && (m = jVar.m()) != null) {
                    sparseArray.put(id, m);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private boolean l(m mVar, j jVar) {
        if (this.I.isEmpty()) {
            return false;
        }
        boolean l = jVar != null ? jVar.l(mVar) : false;
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null) {
                this.I.remove(weakReference);
            } else if (!l) {
                l = jVar2.l(mVar);
            }
        }
        return l;
    }

    private static int p(ArrayList arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    public View A() {
        return this.B;
    }

    public ArrayList B() {
        t();
        return this.v;
    }

    boolean C() {
        return this.F;
    }

    Resources E() {
        return this.n;
    }

    public ArrayList G() {
        if (!this.t) {
            return this.s;
        }
        this.s.clear();
        int size = this.r.size();
        for (int i = 0; i < size; i++) {
            g gVar = (g) this.r.get(i);
            if (gVar.isVisible()) {
                this.s.add(gVar);
            }
        }
        this.t = false;
        this.w = true;
        return this.s;
    }

    public boolean H() {
        return !this.C;
    }

    public boolean I() {
        return this.K;
    }

    boolean J() {
        return this.o;
    }

    public boolean K() {
        return this.p;
    }

    void L(g gVar) {
        this.w = true;
        N(true);
    }

    void M(g gVar) {
        this.t = true;
        N(true);
    }

    public void N(boolean z) {
        if (this.C) {
            this.D = true;
            if (z) {
                this.E = true;
                return;
            }
            return;
        }
        if (z) {
            this.t = true;
            this.w = true;
        }
        i(z);
    }

    public boolean O(MenuItem menuItem, int i) {
        return P(menuItem, null, i);
    }

    public boolean P(MenuItem menuItem, j jVar, int i) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean k = gVar.k();
        o2 b2 = gVar.b();
        boolean z = b2 != null && b2.a();
        if (gVar.j()) {
            boolean expandActionView = gVar.expandActionView() | k;
            if (expandActionView) {
                e(true);
            }
            return expandActionView;
        }
        if (!gVar.hasSubMenu() && !z) {
            if ((i & 1) == 0) {
                e(true);
            }
            return k;
        }
        if ((i & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new m(w(), this, gVar));
        }
        m mVar = (m) gVar.getSubMenu();
        if (z) {
            b2.e(mVar);
        }
        boolean l = l(mVar, jVar) | k;
        if (!l) {
            e(true);
        }
        return l;
    }

    public void R(j jVar) {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.I.remove(weakReference);
            }
        }
    }

    public void S(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(v());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).S(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (findItem = findItem(i2)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    public void T(Bundle bundle) {
        j(bundle);
    }

    public void U(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).U(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(v(), sparseArray);
        }
    }

    public void V(Bundle bundle) {
        k(bundle);
    }

    public void W(a aVar) {
        this.q = aVar;
    }

    public e X(int i) {
        this.x = i;
        return this;
    }

    void Y(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.r.size();
        i0();
        for (int i = 0; i < size; i++) {
            g gVar = (g) this.r.get(i);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        h0();
    }

    protected e Z(int i) {
        b0(0, null, i, null, null);
        return this;
    }

    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int D = D(i3);
        g g = g(i, i2, i3, D, charSequence, this.x);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.y;
        if (contextMenuInfo != null) {
            g.v(contextMenuInfo);
        }
        ArrayList arrayList = this.r;
        arrayList.add(p(arrayList, D), g);
        N(true);
        return g;
    }

    protected e a0(Drawable drawable) {
        b0(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.m.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.m);
    }

    public void c(j jVar, Context context) {
        this.I.add(new WeakReference(jVar));
        jVar.i(context, this);
        this.w = true;
    }

    protected e c0(int i) {
        b0(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.J;
        if (gVar != null) {
            f(gVar);
        }
        this.r.clear();
        N(true);
    }

    public void clearHeader() {
        this.A = null;
        this.z = null;
        this.B = null;
        N(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.q;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected e d0(CharSequence charSequence) {
        b0(0, charSequence, 0, null, null);
        return this;
    }

    public final void e(boolean z) {
        if (this.G) {
            return;
        }
        this.G = true;
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.I.remove(weakReference);
            } else {
                jVar.b(this, z);
            }
        }
        this.G = false;
    }

    protected e e0(View view) {
        b0(0, null, 0, null, view);
        return this;
    }

    public boolean f(g gVar) {
        boolean z = false;
        if (!this.I.isEmpty() && this.J == gVar) {
            i0();
            Iterator it = this.I.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.I.remove(weakReference);
                } else {
                    z = jVar.e(this, gVar);
                    if (z) {
                        break;
                    }
                }
            }
            h0();
            if (z) {
                this.J = null;
            }
        }
        return z;
    }

    public void f0(boolean z) {
        this.L = z;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem findItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) this.r.get(i2);
            if (gVar.getItemId() == i) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return (MenuItem) this.r.get(i);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.q;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    public void h0() {
        this.C = false;
        if (this.D) {
            this.D = false;
            N(this.E);
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.L) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (((g) this.r.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i0() {
        if (this.C) {
            return;
        }
        this.C = true;
        this.D = false;
        this.E = false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return r(i, keyEvent) != null;
    }

    public boolean m(g gVar) {
        boolean z = false;
        if (this.I.isEmpty()) {
            return false;
        }
        i0();
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.I.remove(weakReference);
            } else {
                z = jVar.f(this, gVar);
                if (z) {
                    break;
                }
            }
        }
        h0();
        if (z) {
            this.J = gVar;
        }
        return z;
    }

    public int n(int i) {
        return o(i, 0);
    }

    public int o(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (((g) this.r.get(i2)).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return O(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        g r = r(i, keyEvent);
        boolean O = r != null ? O(r, i2) : false;
        if ((i2 & 2) != 0) {
            e(true);
        }
        return O;
    }

    public int q(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((g) this.r.get(i2)).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    g r(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.H;
        arrayList.clear();
        s(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean J = J();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) arrayList.get(i2);
            char alphabeticShortcut = J ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (J && alphabeticShortcut == '\b' && i == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int n = n(i);
        if (n >= 0) {
            int size = this.r.size() - n;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || ((g) this.r.get(n)).getGroupId() != i) {
                    break;
                }
                Q(n, false);
                i2 = i3;
            }
            N(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        Q(q(i), true);
    }

    void s(List list, int i, KeyEvent keyEvent) {
        boolean J = J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.r.size();
            for (int i2 = 0; i2 < size; i2++) {
                g gVar = (g) this.r.get(i2);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).s(list, i, keyEvent);
                }
                char alphabeticShortcut = J ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((J ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (J && alphabeticShortcut == '\b' && i == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.r.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) this.r.get(i2);
            if (gVar.getGroupId() == i) {
                gVar.t(z2);
                gVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.K = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.r.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) this.r.get(i2);
            if (gVar.getGroupId() == i) {
                gVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.r.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) this.r.get(i2);
            if (gVar.getGroupId() == i && gVar.y(z)) {
                z2 = true;
            }
        }
        if (z2) {
            N(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.o = z;
        N(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.r.size();
    }

    public void t() {
        ArrayList G = G();
        if (this.w) {
            Iterator it = this.I.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.I.remove(weakReference);
                } else {
                    z |= jVar.d();
                }
            }
            if (z) {
                this.u.clear();
                this.v.clear();
                int size = G.size();
                for (int i = 0; i < size; i++) {
                    g gVar = (g) G.get(i);
                    if (gVar.l()) {
                        this.u.add(gVar);
                    } else {
                        this.v.add(gVar);
                    }
                }
            } else {
                this.u.clear();
                this.v.clear();
                this.v.addAll(G());
            }
            this.w = false;
        }
    }

    public ArrayList u() {
        t();
        return this.u;
    }

    protected String v() {
        return "android:menu:actionviewstates";
    }

    public Context w() {
        return this.m;
    }

    public g x() {
        return this.J;
    }

    public Drawable y() {
        return this.A;
    }

    public CharSequence z() {
        return this.z;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return a(0, 0, 0, this.n.getString(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.n.getString(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        g gVar = (g) a(i, i2, i3, charSequence);
        m mVar = new m(this.m, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.n.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.n.getString(i4));
    }

    public e F() {
        return this;
    }
}
