package net.metaquotes.metatrader4.ui.objects;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.no0;
import defpackage.u20;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.ObjectInfoLight;
import net.metaquotes.metatrader4.ui.objects.ObjectsFragment;
import net.metaquotes.metatrader4.ui.objects.i;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ObjectsFragment extends d {
    private final i N0;
    jg2 O0;

    public ObjectsFragment() {
        super(2);
        this.N0 = new i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2(int i, ObjectInfoLight objectInfoLight) {
        if (i == 0) {
            return;
        }
        if (J2()) {
            L2(i);
        } else if (objectInfoLight != null) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_OBJECT_NAME", objectInfoLight.b);
            NavHostFragment.o2(this).K(R.id.nav_object_info, bundle);
        }
    }

    private void T2(i iVar) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || iVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        r0.objectsInfoGet(arrayList);
        iVar.N(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U2(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        if (!r0.objectSelect(i)) {
            throw new IllegalStateException("Illegal type of object: " + i);
        }
        no0.a(i);
        r0.historyChartCursorMode(1000);
        if (ml1.j()) {
            this.O0.c(this);
        } else {
            this.O0.i(R.id.nav_chart, false);
        }
    }

    @Override // defpackage.sc
    protected void I2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            for (ObjectInfoLight objectInfoLight : this.N0.L()) {
                if (objectInfoLight != null) {
                    r0.c0(objectInfoLight.b);
                }
            }
            r0.b(3002);
        }
        T2(this.N0);
        this.N0.Q(i.c.NORMAL);
    }

    @Override // defpackage.sc
    protected boolean K2() {
        return this.N0.a() != this.N0.L().size();
    }

    @Override // defpackage.sc
    protected void M2() {
        if (this.N0.a() == 0) {
            return;
        }
        if (K2()) {
            this.N0.J();
        } else {
            this.N0.K();
        }
    }

    @Override // defpackage.sc
    protected boolean O2(boolean z) {
        if (!super.O2(z)) {
            return false;
        }
        this.N0.Q(z ? i.c.DELETE : i.c.NORMAL);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_object, viewGroup, false);
    }

    @Override // defpackage.sc, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem != null && menuItem.getItemId() == R.id.add_object) {
            NavHostFragment.o2(this).J(R.id.nav_object_add);
            return true;
        }
        boolean c1 = super.c1(menuItem);
        if (c1) {
            this.N0.n();
        }
        return c1;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.objects_title);
        D2();
        T2(this.N0);
    }

    @Override // defpackage.sc, defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.N0.P(new i.f() { // from class: tx1
            @Override // net.metaquotes.metatrader4.ui.objects.i.f
            public final void a(int i, ObjectInfoLight objectInfoLight) {
                ObjectsFragment.this.S2(i, objectInfoLight);
            }
        });
        this.N0.O(new i.e() { // from class: ux1
            @Override // net.metaquotes.metatrader4.ui.objects.i.e
            public final void a(int i) {
                ObjectsFragment.this.U2(i);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        recyclerView.setAdapter(this.N0);
        net.metaquotes.metatrader4.ui.a.l(recyclerView).c().a();
        recyclerView.h(new androidx.recyclerview.widget.f(recyclerView.getContext(), 1));
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // defpackage.sc, defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        super.x2(menu, menuInflater);
        MenuItem add = menu.add(0, R.id.add_object, 0, R.string.object_add_title);
        add.setIcon(new u20(R1()).d(R.drawable.ic_menu_add));
        add.setShowAsAction(2);
    }
}
