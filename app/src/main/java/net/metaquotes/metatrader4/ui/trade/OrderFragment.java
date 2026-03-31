package net.metaquotes.metatrader4.ui.trade;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.d82;
import defpackage.ec0;
import defpackage.hl3;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.mn0;
import defpackage.ms0;
import defpackage.u20;
import defpackage.u33;
import defpackage.w33;
import java.util.Timer;
import java.util.TimerTask;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeSymbol;
import net.metaquotes.metatrader4.types.TradeTransaction;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;
import net.metaquotes.metatrader4.ui.trade.i;
import net.metaquotes.metatrader4.ui.trade.widgets.AmountEdit;
import net.metaquotes.metatrader4.ui.trade.widgets.AmountSpinner;
import net.metaquotes.metatrader4.ui.trade.widgets.PriceSpinner;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class OrderFragment extends net.metaquotes.metatrader4.ui.trade.d implements AdapterView.OnItemSelectedListener, d82, AmountEdit.d, PriceSpinner.c, View.OnClickListener, ec0.a {
    private w33 S0;
    private i T0;
    private mn0 U0;
    private double k1;
    private double l1;
    private d m1;
    jg2 o1;
    private final Timer R0 = new Timer();
    private int V0 = 0;
    private ec0 W0 = null;
    private long X0 = 0;
    private MetaTraderSpinner Y0 = null;
    private AmountSpinner Z0 = null;
    private PriceSpinner a1 = null;
    private PriceSpinner b1 = null;
    private PriceSpinner c1 = null;
    private MetaTraderSpinner d1 = null;
    private Button e1 = null;
    private Button f1 = null;
    private Button g1 = null;
    private View h1 = null;
    private View i1 = null;
    private View j1 = null;
    private boolean n1 = false;
    private final Runnable p1 = new a();
    private final d82 q1 = new b();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OrderFragment.this.y3(0.0d, 0.0d, false);
            if (OrderFragment.this.s0() != null) {
                OrderFragment.this.i1.setEnabled(true);
                OrderFragment.this.Z0.setEnabled(true);
                OrderFragment.this.Y0.setEnabled(true);
                OrderFragment.this.k3(135);
            }
            OrderFragment.this.n1 = false;
            FragmentActivity H = OrderFragment.this.H();
            if (H != null) {
                H.invalidateOptionsMenu();
            }
            OrderFragment.this.D3(true);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (i == 0) {
                if (obj instanceof TradeTransaction) {
                    OrderFragment.this.m3((TradeTransaction) obj);
                }
            } else if (i == 142) {
                OrderFragment.this.j3();
            } else if (i != 143) {
                OrderFragment.this.k3(i);
            } else {
                OrderFragment.this.n3();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements hl3.a {
        c() {
        }

        @Override // hl3.a
        public void a(int i) {
            OrderFragment.this.z3(i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class d extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            OrderFragment.this.m1 = null;
            FragmentActivity H = OrderFragment.this.H();
            if (H != null) {
                H.runOnUiThread(OrderFragment.this.p1);
            }
        }

        private d() {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r1 != 4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A3(net.metaquotes.metatrader4.types.TradeSymbol r5) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.trade.OrderFragment.A3(net.metaquotes.metatrader4.types.TradeSymbol):void");
    }

    private boolean B3(SelectedRecord selectedRecord) {
        if (selectedRecord == null) {
            return false;
        }
        for (int i = 0; i < this.S0.getCount(); i++) {
            TradeSymbol tradeSymbol = (TradeSymbol) this.S0.getItem(i);
            if (tradeSymbol != null && tradeSymbol.b.equals(selectedRecord.b)) {
                z3(i);
                return true;
            }
        }
        return false;
    }

    private void C3() {
        FragmentActivity H = H();
        if (H == null) {
            return;
        }
        Resources resources = H.getResources();
        Typeface a2 = ms0.a(3, H);
        Typeface a3 = ms0.a(2, H);
        TradeTransaction tradeTransaction = this.J0;
        boolean z = tradeTransaction.r == 66 || tradeTransaction.s == 70;
        int c2 = (int) ml1.c(12.0f, resources);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o0(R.string.sell));
        if (z) {
            spannableStringBuilder.append('\n');
            int length = spannableStringBuilder.length();
            if (length > 0) {
                spannableStringBuilder.setSpan(new MetaTraderBaseActivity.b(a2), 0, length, 33);
            }
            spannableStringBuilder.append((CharSequence) resources.getString(R.string.by_market));
            if (spannableStringBuilder.length() > length) {
                spannableStringBuilder.setSpan(new MetaTraderBaseActivity.b(a3, c2), length, spannableStringBuilder.length(), 33);
            }
        }
        this.f1.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(o0(R.string.buy));
        if (z) {
            spannableStringBuilder2.append('\n');
            int length2 = spannableStringBuilder2.length();
            int length3 = spannableStringBuilder2.length();
            if (length3 > 0) {
                spannableStringBuilder2.setSpan(new MetaTraderBaseActivity.b(a2), 0, length3, 33);
            }
            spannableStringBuilder2.append((CharSequence) resources.getString(R.string.by_market));
            if (spannableStringBuilder2.length() > length2) {
                spannableStringBuilder2.setSpan(new MetaTraderBaseActivity.b(a3, c2), length2, spannableStringBuilder2.length(), 33);
            }
        }
        this.e1.setText(spannableStringBuilder2);
        this.g1.setText(z ? R.string.close_buy_by_market : R.string.close);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D3(boolean z) {
        int i = this.J0.r;
        if (i == 65 || i == 69) {
            F3(R.id.request_bar, z);
            F3(R.id.nav_bar, !z);
        }
    }

    private void E3() {
        FragmentActivity H = H();
        if (this.S0 == null || H == null) {
            return;
        }
        View findViewById = H.findViewById(R.id.order_symbol);
        hl3 hl3Var = new hl3(H);
        hl3Var.a(this.S0);
        hl3Var.b(new c());
        F2(hl3Var, findViewById);
    }

    private void F3(int i, boolean z) {
        View findViewById;
        View s0 = s0();
        if (s0 == null || (findViewById = s0.findViewById(i)) == null) {
            return;
        }
        findViewById.setVisibility(z ? 0 : 8);
    }

    private void G3() {
        TradeRecord tradeGet;
        String string;
        int color;
        FragmentActivity H = H();
        Resources resources = H != null ? H.getResources() : null;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (this.g1 == null || r0 == null || resources == null || (tradeGet = r0.tradeGet(this.J0.m)) == null) {
            return;
        }
        try {
            double value = tradeGet.f != this.Z0.getValue() ? (tradeGet.l * this.Z0.getValue()) / tradeGet.f : tradeGet.l;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tradeGet.l > 0.0d) {
                string = resources.getString(R.string.close_with_profit);
                color = i0().getColor(R.color.trade_blue);
            } else {
                string = resources.getString(R.string.close_with_loss);
                color = i0().getColor(R.color.trade_red);
            }
            int indexOf = string.indexOf("%1f");
            if (indexOf < 0) {
                this.g1.setText(R.string.close);
                return;
            }
            String h = c03.h(value);
            spannableStringBuilder.append((CharSequence) string.substring(0, indexOf));
            spannableStringBuilder.append((CharSequence) h);
            spannableStringBuilder.append((CharSequence) string.substring(indexOf + 3));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), indexOf, h.length() + indexOf, 33);
            this.g1.setText(spannableStringBuilder);
        } catch (NullPointerException unused) {
            this.g1.setText(R.string.close);
        }
    }

    private void H3() {
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        StringBuilder sb = new StringBuilder();
        int i = this.V0;
        if (i == 0) {
            B2(this.K0.b);
        } else if (i == 4) {
            if (resources != null) {
                sb.append(resources.getString(R.string.order_modify));
            }
            sb.append(" #");
            sb.append(this.J0.m);
            B2(sb.toString());
        } else if (i == 1) {
            if (resources != null) {
                sb.append(resources.getString(R.string.order_close));
            }
            sb.append(" #");
            sb.append(this.J0.m);
            B2(sb.toString());
        }
        int i2 = this.V0;
        if (i2 != 1 && i2 != 4) {
            z2(this.K0.c);
            return;
        }
        sb.setLength(0);
        sb.append(TradeRecord.c(this.J0.s));
        sb.append(" ");
        c03.u(sb, this.J0.q, true);
        sb.append(' ');
        sb.append(this.J0.o);
        sb.append(" at ");
        TradeTransaction tradeTransaction = this.J0;
        c03.o(sb, tradeTransaction.v, tradeTransaction.p, 0);
        z2(sb.toString());
    }

    private void c3() {
        this.a1.b();
        this.b1.b();
        this.c1.b();
    }

    private void d3() {
        ec0 ec0Var = this.W0;
        if (ec0Var != null) {
            TradeTransaction tradeTransaction = this.J0;
            ec0Var.d(tradeTransaction == null ? 0L : tradeTransaction.x);
            this.W0.e();
        }
    }

    private TradeTransaction e3(TradeTransaction tradeTransaction) {
        if (tradeTransaction == null) {
            return null;
        }
        TradeTransaction tradeTransaction2 = new TradeTransaction();
        tradeTransaction2.m = tradeTransaction.m;
        tradeTransaction2.n = tradeTransaction.n;
        tradeTransaction2.o = tradeTransaction.o;
        tradeTransaction2.p = tradeTransaction.p;
        tradeTransaction2.q = tradeTransaction.q;
        tradeTransaction2.r = tradeTransaction.r;
        tradeTransaction2.s = tradeTransaction.s;
        tradeTransaction2.t = tradeTransaction.t;
        tradeTransaction2.u = tradeTransaction.u;
        tradeTransaction2.v = tradeTransaction.v;
        tradeTransaction2.w = tradeTransaction.w;
        tradeTransaction2.x = tradeTransaction.x;
        tradeTransaction2.y = tradeTransaction.y;
        tradeTransaction2.z = tradeTransaction.z;
        return tradeTransaction2;
    }

    private boolean f3(SelectedRecord selectedRecord) {
        return selectedRecord != null && selectedRecord.b() > 0.0d && selectedRecord.a() > 0.0d && selectedRecord.b() <= selectedRecord.a();
    }

    private boolean g3(TradeTransaction tradeTransaction) {
        if (tradeTransaction == null) {
            return false;
        }
        return tradeTransaction.r != 71 || tradeTransaction.v > 0.0d;
    }

    private boolean h3(TradeTransaction tradeTransaction, SelectedRecord selectedRecord) {
        return tradeTransaction != null && tradeTransaction.v > 0.0d && i3(tradeTransaction, selectedRecord);
    }

    private boolean i3(TradeTransaction tradeTransaction, SelectedRecord selectedRecord) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        return r0 != null && g3(tradeTransaction) && f3(selectedRecord) && r0.tradeCheckTransaction(tradeTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.request_state);
        if (textView != null) {
            textView.setText(R.string.request_in_way);
        }
        F3(R.id.request_status_row, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(int i) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        int i2 = this.J0.r;
        boolean z = i2 == 65 || i2 == 69;
        this.Z0.setEnabled(true);
        this.Y0.setEnabled(true);
        TextView textView = (TextView) s0.findViewById(R.id.request_state);
        if (textView != null) {
            textView.setText(TradeTransaction.c(i));
            textView.setGravity(17);
            textView.setVisibility(0);
            F3(R.id.request_row, false);
            F3(R.id.request_status_row, z);
        }
        View findViewById = s0.findViewById(R.id.spinner_progress);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        this.n1 = false;
        this.i1.setEnabled(true);
        if (z) {
            F3(R.id.nav_bar, false);
        }
        FragmentActivity H = H();
        if (H != null) {
            H.invalidateOptionsMenu();
        }
    }

    private void l3() {
        TextView textView;
        View s0 = s0();
        if (s0 == null || (textView = (TextView) s0.findViewById(R.id.request_state)) == null) {
            return;
        }
        textView.setText(R.string.request_in_way);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(TradeTransaction tradeTransaction) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        y3(tradeTransaction.y, tradeTransaction.z, true);
        View findViewById = s0.findViewById(R.id.spinner_progress);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        F3(R.id.request_status_row, false);
        this.Z0.setEnabled(true);
        this.Y0.setEnabled(true);
        D3(false);
        D3(false);
        d dVar = new d();
        this.m1 = dVar;
        this.R0.schedule(dVar, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3() {
        TextView textView;
        View s0 = s0();
        if (s0 == null || (textView = (TextView) s0.findViewById(R.id.request_state)) == null) {
            return;
        }
        textView.setText(R.string.request_in_process);
    }

    private void o3() {
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || s0 == null) {
            return;
        }
        this.k1 = 0.0d;
        this.l1 = 0.0d;
        TradeTransaction tradeTransaction = this.J0;
        int i = tradeTransaction.r;
        tradeTransaction.r = 0;
        if (r0.tradeTransaction(tradeTransaction)) {
            this.n1 = true;
            F3(R.id.request_status_row, true);
            F3(R.id.request_row, false);
            this.Z0.setEnabled(false);
            this.Y0.setEnabled(false);
            this.i1.setEnabled(false);
            View findViewById = s0.findViewById(R.id.request_status);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            View findViewById2 = s0.findViewById(R.id.spinner_progress);
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
            View findViewById3 = s0.findViewById(R.id.hint);
            if (findViewById3 != null) {
                findViewById3.setVisibility(8);
            }
            l3();
            FragmentActivity H = H();
            if (H != null) {
                H.invalidateOptionsMenu();
            }
        }
        this.J0.r = i;
    }

    private void p3() {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        int i = tradeTransaction.r;
        if (i == 64) {
            t3(true);
        } else if (i == 66) {
            u3(true);
        } else if (i == 65) {
            v3(true);
        }
    }

    private void q3() {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        int i = tradeTransaction.r;
        if (i == 64) {
            tradeTransaction.r = 68;
            t3(false);
        } else if (i == 66) {
            tradeTransaction.r = 70;
            u3(false);
        } else if (i == 65) {
            tradeTransaction.r = 69;
            v3(tradeTransaction.s == 0);
        }
    }

    private void r3() {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        tradeTransaction.r = 71;
        K2();
    }

    private void s3() {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        tradeTransaction.r = 67;
        K2();
    }

    private void t3(boolean z) {
        SelectedRecord selectedRecord;
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null || (selectedRecord = this.K0) == null) {
            return;
        }
        if (tradeTransaction.r == 68) {
            tradeTransaction.t = 0.0d;
            tradeTransaction.u = 0.0d;
            tradeTransaction.v = tradeTransaction.s == 0 ? selectedRecord.b() : selectedRecord.a();
        } else if (z) {
            tradeTransaction.s = 0;
            tradeTransaction.v = selectedRecord.a();
        } else {
            tradeTransaction.s = 1;
            tradeTransaction.v = selectedRecord.b();
        }
        K2();
    }

    private void u3(boolean z) {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        tradeTransaction.v = 0.0d;
        if (this.V0 == 1) {
            tradeTransaction.r = 70;
            tradeTransaction.s = 0;
        } else if (z) {
            tradeTransaction.s = 0;
        } else {
            tradeTransaction.s = 1;
        }
        K2();
    }

    private void v3(boolean z) {
        d dVar = this.m1;
        if (dVar != null) {
            dVar.cancel();
            this.m1 = null;
        }
        if (this.V0 == 1) {
            TradeTransaction tradeTransaction = this.J0;
            tradeTransaction.t = 0.0d;
            tradeTransaction.u = 0.0d;
            tradeTransaction.r = 69;
            tradeTransaction.s = 0;
            tradeTransaction.v = z ? this.k1 : this.l1;
        } else {
            TradeTransaction tradeTransaction2 = this.J0;
            tradeTransaction2.r = 65;
            if (z) {
                tradeTransaction2.s = 0;
                tradeTransaction2.v = this.l1;
            } else {
                tradeTransaction2.s = 1;
                tradeTransaction2.v = this.k1;
            }
        }
        K2();
    }

    private void w3() {
        TradeTransaction tradeTransaction = this.J0;
        if (tradeTransaction == null) {
            return;
        }
        int i = tradeTransaction.r;
        if (i == 64) {
            t3(false);
        } else if (i == 66) {
            u3(false);
        } else if (i == 65) {
            v3(false);
        }
    }

    private void x3(int i) {
        i.a aVar;
        int i2;
        if (i < 0 || i >= this.T0.getCount() || (aVar = (i.a) this.T0.getItem(i)) == null) {
            return;
        }
        TradeTransaction tradeTransaction = this.J0;
        int i3 = tradeTransaction.r;
        int i4 = aVar.b;
        if (i3 == i4 && tradeTransaction.s == aVar.c) {
            return;
        }
        int i5 = this.V0;
        if (i5 == 4) {
            tradeTransaction.r = 71;
        } else {
            tradeTransaction.r = i4;
        }
        if (i5 != 1 && i5 != 4) {
            tradeTransaction.s = aVar.c;
        }
        int i6 = tradeTransaction.r;
        boolean z = i6 == 67;
        boolean z2 = i6 == 64 || i6 == 68;
        boolean z3 = i6 == 66 || i6 == 70;
        boolean z4 = i6 == 65 || i6 == 69;
        boolean z5 = i6 == 71;
        int i7 = tradeTransaction.s;
        boolean z6 = i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5;
        F3(R.id.price_row, (z && !z3) || (z6 && z5));
        F3(R.id.expiration_row, (z && !z3) || (z6 && z5));
        F3(R.id.place_bar, z && !z3);
        F3(R.id.deviation_row, z2);
        F3(R.id.nav_bar, (z || z5) ? false : true);
        F3(R.id.market_hint, z3);
        F3(R.id.request_bar, z4);
        F3(R.id.request_row, z4);
        F3(R.id.quotes, !z4);
        F3(R.id.modify_bar, z5);
        F3(R.id.modify_row, z5);
        if (z4) {
            F3(R.id.request_row, true);
            D3(true);
            Runnable runnable = this.p1;
            if (runnable != null && this.k1 != 0.0d && this.l1 != 0.0d) {
                runnable.run();
            }
            this.i1.setEnabled(true);
        } else {
            N2(this.K0);
            this.n1 = false;
        }
        F3(R.id.request_status_row, false);
        if (z5) {
            View s0 = s0();
            TextView textView = s0 == null ? null : (TextView) s0.findViewById(R.id.modify_hint);
            if (textView != null && this.K0 != null) {
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                TradeSymbol selectedGetTradable = r0 != null ? r0.selectedGetTradable(this.K0.a) : null;
                if (selectedGetTradable == null || (i2 = selectedGetTradable.j) == 0) {
                    F3(R.id.modify_row, false);
                } else {
                    textView.setText(p0(R.string.sltp_mode_hint, Integer.valueOf(i2)));
                }
            }
        }
        O2(this.J0, this.K0);
        FragmentActivity H = H();
        if (H != null) {
            H.invalidateOptionsMenu();
        }
        C3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3(double d2, double d3, boolean z) {
        int i = this.J0.r;
        if ((i == 65 || i == 69) && s0() != null) {
            this.k1 = d2;
            this.l1 = d3;
            if (z) {
                MQString mQString = new MQString();
                SelectedRecord selectedRecord = this.K0;
                N2(new SelectedRecord(0, mQString, mQString, selectedRecord.d, selectedRecord.f, this.k1, this.l1, 0.0d, 0.0d, 0, (byte) 1, 0L, 0.0d));
            } else {
                N2(this.K0);
            }
            F3(R.id.quotes, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z3(int i) {
        w33 w33Var = this.S0;
        if (w33Var == null || i < 0 || i >= w33Var.getCount()) {
            return;
        }
        A3((TradeSymbol) this.S0.getItem(i));
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a
    protected void O2(TradeTransaction tradeTransaction, SelectedRecord selectedRecord) {
        if (net.metaquotes.metatrader4.terminal.a.r0() == null || tradeTransaction == null || selectedRecord == null) {
            this.h1.setEnabled(false);
            this.f1.setEnabled(false);
            this.e1.setEnabled(false);
            this.h1.setEnabled(false);
            this.j1.setEnabled(false);
            return;
        }
        TradeTransaction e3 = e3(tradeTransaction);
        if (e3.r == 67) {
            this.h1.setEnabled(i3(e3, selectedRecord));
        }
        if (e3.r == 64) {
            e3.s = 1;
            e3.v = selectedRecord.b();
            this.f1.setEnabled(i3(e3, selectedRecord));
            e3.s = 0;
            e3.v = selectedRecord.a();
            this.e1.setEnabled(i3(e3, selectedRecord));
        }
        if (e3.r == 66) {
            e3.v = 0.0d;
            e3.s = 1;
            this.f1.setEnabled(i3(e3, selectedRecord));
            e3.s = 0;
            this.e1.setEnabled(i3(e3, selectedRecord));
        }
        int i = e3.r;
        if (i == 65 || i == 69) {
            this.h1.setEnabled(i3(e3, selectedRecord));
        }
        if (e3.r == 71) {
            this.j1.setEnabled(h3(e3, selectedRecord));
        }
        int i2 = e3.r;
        if (i2 == 64 || i2 == 66) {
            G3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        w33 w33Var = new w33(R1());
        this.S0 = w33Var;
        w33Var.a();
        if (this.S0.getCount() == 0) {
            this.o1.c(this);
        }
        this.T0 = new i(H());
        this.U0 = new mn0(H());
        ec0 a2 = ec0.a(R1(), R.string.expiration);
        this.W0 = a2;
        if (a2 != null) {
            a2.c(this);
        }
        Bundle L = L();
        if (L == null) {
            this.V0 = 0;
            this.o1.c(this);
        } else {
            boolean isEmpty = TextUtils.isEmpty(L.getString("symbol", null));
            boolean z = L.getInt("order", -1) >= 0;
            if (isEmpty && !z) {
                this.o1.c(this);
            }
            this.V0 = L.getInt("action", 0);
        }
        return layoutInflater.inflate(R.layout.fragment_order, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.order_symbol) {
            return super.c1(menuItem);
        }
        E3();
        return true;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 2000, this.q1);
        d dVar = this.m1;
        if (dVar != null) {
            dVar.cancel();
            this.m1 = null;
        }
    }

    @Override // ec0.a
    public void h(long j) {
        if (this.X0 <= 0 || j != 0) {
            this.J0.x = j;
            this.X0 = j;
            this.U0.d(j);
            if (j == 0) {
                this.d1.setSelection(0);
            }
            O2(this.J0, this.K0);
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.e((short) 2000, this.q1);
        H3();
        Runnable runnable = this.p1;
        if (runnable == null || this.k1 == 0.0d || this.l1 == 0.0d) {
            return;
        }
        runnable.run();
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.S0.getCount() == 0) {
            return;
        }
        D2();
        H3();
    }

    @Override // net.metaquotes.metatrader4.ui.trade.a, defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        if (this.K0 == null || this.J0 == null) {
            return;
        }
        this.Y0 = (MetaTraderSpinner) view.findViewById(R.id.order_type);
        this.Z0 = (AmountSpinner) view.findViewById(R.id.volume);
        this.a1 = (PriceSpinner) view.findViewById(R.id.sl);
        this.b1 = (PriceSpinner) view.findViewById(R.id.tp);
        PriceSpinner priceSpinner = (PriceSpinner) view.findViewById(R.id.deviation);
        this.c1 = (PriceSpinner) view.findViewById(R.id.price);
        this.e1 = (Button) view.findViewById(R.id.button_buy);
        this.f1 = (Button) view.findViewById(R.id.button_sell);
        this.g1 = (Button) view.findViewById(R.id.button_close);
        this.h1 = view.findViewById(R.id.button_place);
        this.j1 = view.findViewById(R.id.button_modify);
        this.i1 = view.findViewById(R.id.button_request);
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) view.findViewById(R.id.expiration);
        this.d1 = metaTraderSpinner;
        if (this.Z0 == null || this.a1 == null || this.b1 == null || priceSpinner == null || this.c1 == null || this.e1 == null || this.f1 == null || this.g1 == null || metaTraderSpinner == null || this.h1 == null || this.Y0 == null || this.i1 == null || this.j1 == null || this.S0.getCount() == 0) {
            return;
        }
        if (!B3(this.K0)) {
            this.o1.c(this);
            return;
        }
        this.Z0.setValue(this.J0.q);
        this.d1.setAdapter((SpinnerAdapter) this.U0);
        MetaTraderSpinner metaTraderSpinner2 = this.Y0;
        if (metaTraderSpinner2 != null) {
            metaTraderSpinner2.setAdapter((SpinnerAdapter) this.T0);
            this.Y0.setOnItemSelectedListener(this);
            F3(R.id.order_type, this.V0 == 0);
            x3(0);
        }
        int i = this.V0;
        if (i == 1) {
            this.Z0.setMaxValue(this.J0.q);
            this.a1.setEnabled(false);
            this.b1.setEnabled(false);
            this.a1.d(this.J0.t, this.K0.d);
            this.b1.d(this.J0.u, this.K0.d);
            TradeTransaction tradeTransaction = this.J0;
            if (tradeTransaction.t == 0.0d) {
                this.a1.setAsStatic(c03.n(0.0d, tradeTransaction.p, 0));
            }
            TradeTransaction tradeTransaction2 = this.J0;
            if (tradeTransaction2.u == 0.0d) {
                this.b1.setAsStatic(c03.n(0.0d, tradeTransaction2.p, 0));
            }
        } else if (i == 4) {
            PriceSpinner priceSpinner2 = this.c1;
            TradeTransaction tradeTransaction3 = this.J0;
            priceSpinner2.d(tradeTransaction3.v, tradeTransaction3.p);
            PriceSpinner priceSpinner3 = this.a1;
            TradeTransaction tradeTransaction4 = this.J0;
            priceSpinner3.d(tradeTransaction4.t, tradeTransaction4.p);
            PriceSpinner priceSpinner4 = this.b1;
            TradeTransaction tradeTransaction5 = this.J0;
            priceSpinner4.d(tradeTransaction5.u, tradeTransaction5.p);
            long j = this.J0.x;
            this.X0 = j;
            this.d1.setSelection(j > 0 ? 1 : 0);
            this.U0.d(this.J0.x);
        }
        priceSpinner.setValue(this.J0.w);
        this.e1.setOnClickListener(this);
        this.f1.setOnClickListener(this);
        this.g1.setOnClickListener(this);
        this.h1.setOnClickListener(this);
        this.i1.setOnClickListener(this);
        this.j1.setOnClickListener(this);
        this.a1.setOnAmountChangeListener(this);
        this.a1.setOnInitialPriceListener(this);
        this.b1.setOnAmountChangeListener(this);
        this.b1.setOnInitialPriceListener(this);
        this.c1.setOnAmountChangeListener(this);
        this.c1.setOnInitialPriceListener(this);
        priceSpinner.setOnAmountChangeListener(this);
        this.Z0.setOnAmountChangeListener(this);
        this.U0.c(this);
        this.d1.setOnItemSelectedListener(this);
        if (this.V0 == 1) {
            this.e1.setVisibility(8);
            this.f1.setVisibility(8);
            this.g1.setVisibility(0);
            View findViewById = view.findViewById(R.id.button_sep);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        } else {
            this.e1.setVisibility(0);
            this.f1.setVisibility(0);
            this.g1.setVisibility(8);
        }
        if (this.V0 == 4) {
            this.Z0.setEnabled(false);
        }
        C3();
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.PriceSpinner.c
    public double o(View view) {
        SelectedRecord selectedRecord = this.K0;
        if (selectedRecord != null) {
            return selectedRecord.b();
        }
        return 0.0d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button_buy /* 2131362040 */:
                c3();
                p3();
                break;
            case R.id.button_close /* 2131362042 */:
                q3();
                break;
            case R.id.button_modify /* 2131362059 */:
                c3();
                r3();
                break;
            case R.id.button_place /* 2131362061 */:
                c3();
                s3();
                break;
            case R.id.button_request /* 2131362063 */:
                o3();
                break;
            case R.id.button_sell /* 2131362065 */:
                c3();
                w3();
                break;
            case R.id.expiration_time_change /* 2131362320 */:
                d3();
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ec0 ec0Var;
        int id = adapterView.getId();
        if (id != R.id.expiration) {
            if (id != R.id.order_type) {
                return;
            }
            x3(i);
            return;
        }
        int intValue = ((Integer) this.U0.getItem(i)).intValue();
        this.U0.f(intValue == 1);
        this.U0.d(this.X0);
        if (intValue == 1) {
            this.J0.x = this.X0;
        } else {
            this.J0.x = 0L;
        }
        if (intValue == 1 && this.X0 == 0 && (ec0Var = this.W0) != null) {
            ec0Var.e();
        }
        O2(this.J0, this.K0);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.widgets.AmountEdit.d
    public void s(View view, int i) {
        if (this.K0 == null) {
            Journal.add("Orders", "selected symbol not found");
            return;
        }
        double d2 = u33.d(i / ((int) Math.pow(10.0d, r0.d)), this.K0.d);
        switch (view.getId()) {
            case R.id.deviation /* 2131362234 */:
                this.J0.w = i;
                break;
            case R.id.price /* 2131362863 */:
                this.J0.v = d2;
                break;
            case R.id.sl /* 2131363035 */:
                this.J0.t = d2;
                break;
            case R.id.tp /* 2131363202 */:
                this.J0.u = d2;
                break;
            case R.id.volume /* 2131363254 */:
                this.J0.q = i;
                this.T0.d(i);
                x3(this.Y0.getSelectedItemPosition());
                G3();
                break;
        }
        I2();
        O2(this.J0, this.K0);
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        super.x2(menu, menuInflater);
        if (this.V0 == 0) {
            MenuItem add = menu.add(0, R.id.order_symbol, 0, R.string.symbol);
            add.setIcon(new u20(R1()).d(R.drawable.ic_change_symbol));
            add.setEnabled(!this.n1);
            add.setShowAsAction(2);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
