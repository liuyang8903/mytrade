package net.metaquotes.metatrader4.ui.selected;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import defpackage.d82;
import defpackage.dm0;
import defpackage.h02;
import defpackage.jg2;
import defpackage.ky1;
import defpackage.lc1;
import defpackage.lj1;
import defpackage.lm0;
import defpackage.mc2;
import defpackage.ml1;
import defpackage.pw2;
import defpackage.u20;
import defpackage.zh1;
import defpackage.zl2;
import java.util.ArrayList;
import net.metaquotes.common.ui.CardView;
import net.metaquotes.common.ui.RobotoButton;
import net.metaquotes.common.ui.RobotoTextView;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;
import net.metaquotes.metatrader4.ui.selected.SelectedFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SelectedFragment extends net.metaquotes.metatrader4.ui.selected.b implements AdapterView.OnItemClickListener, View.OnClickListener, AdapterView.OnItemLongClickListener {
    private zl2 J0;
    private int K0;
    private View L0;
    private TextView M0;
    private View N0;
    private View O0;
    private ListView P0;
    jg2 Q0;
    h02 R0;
    private final d82 S0;
    private final d82 T0;
    private final d82 U0;
    d82 V0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (!SelectedFragment.this.J0.h() || SelectedFragment.this.s0() == null || SelectedFragment.this.P0 == null) {
                return;
            }
            for (int i3 = 0; i3 < SelectedFragment.this.P0.getChildCount(); i3++) {
                ((BaseSelectedView) SelectedFragment.this.P0.getChildAt(i3)).a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void B(int i);

        void w(int i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class c extends pw2 {
        public c(ListView listView) {
            super(listView);
            l(true, true);
        }

        @Override // defpackage.pw2
        protected void k(int i) {
            super.k(i);
            if (i == 4) {
                if (d() != 1) {
                    SelectedFragment.this.Q0.d(R.id.content, R.id.nav_trade, null);
                    return;
                }
                ky1 H = SelectedFragment.this.H();
                if (H instanceof b) {
                    b bVar = (b) H;
                    SelectedRecord selectedRecord = (SelectedRecord) SelectedFragment.this.J0.getItem(c());
                    if (selectedRecord != null) {
                        bVar.B(selectedRecord.a);
                    }
                }
            }
        }
    }

    public SelectedFragment() {
        super(2);
        this.K0 = 0;
        this.S0 = new d82() { // from class: vl2
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                SelectedFragment.this.P2(i, i2, obj);
            }
        };
        this.T0 = new a();
        this.U0 = new d82() { // from class: wl2
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                SelectedFragment.this.Q2(i, i2, obj);
            }
        };
        this.V0 = new d82() { // from class: xl2
            @Override // defpackage.d82
            public final void a(int i, int i2, Object obj) {
                SelectedFragment.this.R2(i, i2, obj);
            }
        };
    }

    private void O2(View view) {
        this.O0 = view.findViewById(R.id.rate_layout);
        this.L0 = view.findViewById(R.id.text_yes);
        this.N0 = view.findViewById(R.id.text_no);
        this.M0 = (TextView) view.findViewById(R.id.rate_text);
        if (this.K0 != 0) {
            X2(this.L0, R.string.rate_it);
            X2(this.N0, R.string.rate_not_now);
            int i = this.K0;
            if (i == 1) {
                X2(this.M0, R.string.rate_hint);
            } else if (i == 2) {
                X2(this.M0, R.string.rate_us);
            }
        } else {
            X2(this.L0, R.string.rate_yes);
            X2(this.N0, R.string.rate_no);
            X2(this.M0, R.string.rate_text);
        }
        CardView cardView = (CardView) view.findViewById(R.id.cardview_no);
        CardView cardView2 = (CardView) view.findViewById(R.id.cardview_yes);
        View view2 = this.L0;
        if (view2 == null || this.N0 == null || this.M0 == null || cardView == null || cardView2 == null) {
            return;
        }
        view2.setOnClickListener(this);
        this.N0.setOnClickListener(this);
        int T2 = T2(this.L0) + this.L0.getPaddingLeft() + this.L0.getPaddingRight();
        cardView.setMinimumWidth(T2);
        cardView2.setMinimumWidth(T2);
        this.L0.setMinimumWidth(T2);
        this.N0.setMinimumWidth(T2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P2(int i, int i2, Object obj) {
        Z2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q2(int i, int i2, Object obj) {
        a3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(int i, int i2, Object obj) {
        v2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(SelectedRecord selectedRecord, lj1 lj1Var, DialogInterface dialogInterface, int i) {
        U2(selectedRecord, lj1Var.d(i));
        dialogInterface.dismiss();
    }

    private int T2(View view) {
        Paint paint = view instanceof RobotoButton ? ((RobotoButton) view).getPaint() : view instanceof RobotoTextView ? ((TextView) view).getPaint() : new Paint();
        Rect rect = new Rect();
        H().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        paint.getTextBounds(o0(R.string.rate_yes), 0, o0(R.string.rate_yes).length(), rect);
        int width = rect.width() + rect.left;
        paint.getTextBounds(o0(R.string.rate_no), 0, o0(R.string.rate_no).length(), rect);
        int width2 = rect.width() + rect.left;
        paint.getTextBounds(o0(R.string.rate_not_now), 0, o0(R.string.rate_not_now).length(), rect);
        int width3 = rect.width() + rect.left;
        paint.getTextBounds(o0(R.string.rate_it), 0, o0(R.string.rate_it).length(), rect);
        return Math.max(Math.max(width, width2), Math.max(width3, rect.width() + rect.left));
    }

    private void U2(SelectedRecord selectedRecord, int i) {
        ky1 H = H();
        if (H instanceof b) {
            b bVar = (b) H;
            if (i == R.id.menu_selected_new_order) {
                if (selectedRecord != null) {
                    this.R0.g(selectedRecord.b);
                }
            } else if (i == R.id.menu_chart) {
                if (selectedRecord != null) {
                    bVar.B(selectedRecord.a);
                }
            } else if (i == R.id.menu_properties) {
                if (selectedRecord != null) {
                    bVar.w(selectedRecord.a);
                }
            } else if (i == R.id.menu_mode) {
                Settings.o("MarketWatch.ViewMode", Settings.c("MarketWatch.ViewMode", 1) == 1 ? 0 : 1);
                a3();
            }
        }
    }

    private void V2() {
        this.K0 = 0;
        X2(this.N0, R.string.rate_no);
        X2(this.L0, R.string.rate_yes);
        X2(this.M0, R.string.rate_text);
        View view = this.O0;
        if (view != null) {
            view.setVisibility(8);
        }
        mc2.f();
    }

    private void W2() {
        this.Q0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_send_description, null);
    }

    private void X2(View view, int i) {
        try {
            if (view instanceof TextView) {
                ((TextView) view).setText(i);
            }
        } catch (Resources.NotFoundException | IllegalStateException | NullPointerException unused) {
        }
    }

    private void Y2() {
        String packageName;
        FragmentActivity H = H();
        if (H == null || (packageName = H.getPackageName()) == null || packageName.length() == 0) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
            intent.addFlags(1207959552);
            H.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Journal.add("Android", "Unable to open market application");
            H.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
        View view = this.O0;
        if (view != null) {
            view.setVisibility(8);
        }
        mc2.a();
    }

    private void Z2() {
        View s0;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (r0.selectedGet(arrayList)) {
            this.J0.c(arrayList);
            if (y0() && (s0 = s0()) != null) {
                ViewFlipper viewFlipper = (ViewFlipper) s0.findViewById(R.id.view_flipper);
                EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
                if (this.P0 == null || viewFlipper == null || emptyDataStub == null) {
                    return;
                }
                int i = (arrayList.isEmpty() || !r0.accountsIsBasesVisible()) ? 0 : 1;
                if (i == 0) {
                    emptyDataStub.h(EmptyDataStub.a.n);
                } else {
                    emptyDataStub.g();
                }
                viewFlipper.setDisplayedChild(i);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_selected_symbols, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Publisher.unsubscribe(32767, this.U0);
    }

    public void a3() {
        int c2;
        ListView listView;
        if (this.J0 == null || (c2 = Settings.c("MarketWatch.ViewMode", 0)) == this.J0.g()) {
            return;
        }
        zl2 zl2Var = new zl2(this.J0.f(), c2);
        zl2Var.a(this.J0);
        this.J0.d();
        this.J0 = zl2Var;
        if (!y0() || s0() == null || (listView = this.P0) == null) {
            return;
        }
        listView.setAdapter((ListAdapter) this.J0);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_symbols) {
            this.Q0.d(R.id.content, R.id.nav_symbols_folders, null);
            lm0.a.SYMBOLS.e();
            return true;
        }
        if (itemId != R.id.menu_edit) {
            return super.c1(menuItem);
        }
        this.Q0.d(R.id.content, R.id.nav_quotes_edit, null);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        Publisher.unsubscribe(9100, this.S0);
        Publisher.unsubscribe(9101, this.T0);
        Publisher.unsubscribe(1, this.V0);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        if (z0() || A0()) {
            return;
        }
        Z2();
        Publisher.subscribe(9100, this.S0);
        Publisher.subscribe(9101, this.T0);
        Publisher.subscribe(1, this.V0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        A2(R.string.tab_quotes);
        if (this.O0 != null) {
            if (mc2.e()) {
                this.O0.setVisibility(0);
                mc2.k();
            } else {
                this.O0.setVisibility(8);
                this.K0 = 0;
            }
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.J0 = new zl2(H(), Settings.c("MarketWatch.ViewMode", 1));
        ListView listView = (ListView) view.findViewById(R.id.selected_list);
        this.P0 = listView;
        if (listView != null) {
            net.metaquotes.metatrader4.ui.a.l(listView).c().a();
            new lc1(this.P0, R.id.list_view_state_quotes).a(t0());
            this.P0.setAdapter((ListAdapter) this.J0);
            this.P0.setOnItemClickListener(this);
            if (!ml1.j()) {
                ListView listView2 = this.P0;
                listView2.setOnTouchListener(new c(listView2));
            }
            this.P0.setOnItemLongClickListener(this);
        }
        Publisher.subscribe(32767, this.U0);
        O2(view);
        lm0.a.MARKET_WATCH.e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long j;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (view == null || r0 == null || H == null) {
            return;
        }
        try {
            j = H.getPackageManager().getPackageInfo(H.getPackageName(), 0).lastUpdateTime / 1000;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            j = -1;
        }
        int id = view.getId();
        if (id != R.id.text_yes) {
            if (id == R.id.text_no) {
                int i = this.K0;
                if (i == 0) {
                    X2(this.L0, R.string.rate_it);
                    X2(this.N0, R.string.rate_not_now);
                    X2(this.M0, R.string.rate_us);
                    this.K0 = 2;
                    return;
                }
                if (i == 1 || i == 2) {
                    dm0.r(mc2.d(), mc2.b(), j);
                    V2();
                    return;
                }
                return;
            }
            return;
        }
        int i2 = this.K0;
        if (i2 == 0) {
            X2(this.L0, R.string.rate_it);
            X2(this.N0, R.string.rate_not_now);
            X2(this.M0, R.string.rate_hint);
            this.K0 = 1;
            return;
        }
        if (i2 == 1) {
            dm0.p((mc2.d() + (System.currentTimeMillis() / 1000)) - mc2.c(), mc2.b() + 1, j);
            Y2();
        } else {
            if (i2 != 2) {
                return;
            }
            dm0.o(mc2.d(), mc2.b(), j);
            V2();
            mc2.j();
            W2();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ky1 H = H();
        if (H instanceof b) {
            b bVar = (b) H;
            if (!ml1.j()) {
                adapterView.showContextMenuForChild(view);
                return;
            }
            SelectedRecord selectedRecord = (SelectedRecord) this.J0.getItem(i);
            if (selectedRecord != null) {
                bVar.B(selectedRecord.a);
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        final SelectedRecord selectedRecord;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        boolean z = false;
        if (r0 == null || H == null || (selectedRecord = (SelectedRecord) this.J0.getItem(i)) == null) {
            return false;
        }
        int i2 = Settings.c("MarketWatch.ViewMode", 1) == 0 ? R.string.view_mode_extended : R.string.view_mode_simple;
        final lj1 lj1Var = new lj1(H);
        if (r0.tradeAllowed() && r0.selectedIsTradable(selectedRecord.a) && selectedRecord.f() >= 0) {
            z = true;
        }
        lj1Var.c(H.getString(R.string.menu_new_order), R.id.menu_selected_new_order, z);
        if (!ml1.j()) {
            lj1Var.a(H.getString(R.string.menu_chart), R.id.menu_chart);
        }
        lj1Var.a(H.getString(R.string.menu_symbol_info), R.id.menu_properties);
        lj1Var.a(H.getString(i2), R.id.menu_mode);
        zh1 zh1Var = new zh1(H);
        zh1Var.u(selectedRecord.b);
        zh1Var.c(lj1Var, new DialogInterface.OnClickListener() { // from class: ul2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                SelectedFragment.this.S2(selectedRecord, lj1Var, dialogInterface, i3);
            }
        });
        zh1Var.a().show();
        return true;
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        u20 u20Var = new u20(N());
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        MenuItem add = menu.add(0, R.id.menu_symbols, 1, R.string.menu_add);
        add.setIcon(u20Var.d(R.drawable.ic_menu_add));
        add.setShowAsAction(6);
        if (r0 != null) {
            add.setEnabled(r0.s0());
        }
        MenuItem add2 = menu.add(0, R.id.menu_edit, 1, R.string.menu_edit);
        add2.setIcon(u20Var.d(R.drawable.ic_edit));
        add2.setShowAsAction(6);
    }
}
