package net.metaquotes.metatrader4.ui.symbols;

import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.jg2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.SymbolInfo;
import net.metaquotes.metatrader4.ui.symbols.SymbolInfoFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SymbolInfoFragment extends net.metaquotes.metatrader4.ui.symbols.a {
    jg2 J0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a extends AsyncTask {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SymbolInfo doInBackground(Integer... numArr) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null || numArr.length != 1) {
                return null;
            }
            return r0.symbolsInfo(numArr[0].intValue());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(SymbolInfo symbolInfo) {
            if (symbolInfo != null) {
                try {
                    SymbolInfoFragment.this.M2(symbolInfo);
                } catch (WindowManager.BadTokenException unused) {
                }
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            try {
                SymbolInfoFragment.this.O2();
            } catch (WindowManager.BadTokenException unused) {
            }
        }

        private a() {
        }
    }

    private void L2(ViewGroup viewGroup, LayoutInflater layoutInflater, String str, CharSequence charSequence) {
        if (viewGroup == null || layoutInflater == null || str == null || charSequence == null) {
            return;
        }
        View inflate = layoutInflater.inflate(R.layout.record_symbol_info_line, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.value);
        if (textView2 != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence);
            }
        }
        viewGroup.addView(inflate, new TableLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2(SymbolInfo symbolInfo) {
        double d;
        String sb;
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        B2(symbolInfo.a);
        z2(symbolInfo.b);
        FragmentActivity H = H();
        if (H == null) {
            return;
        }
        H.invalidateOptionsMenu();
        View findViewById = s0.findViewById(R.id.progress);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) s0.findViewById(R.id.info);
        LayoutInflater layoutInflater = (LayoutInflater) H.getSystemService("layout_inflater");
        viewGroup.removeAllViews();
        if (symbolInfo.d > 0) {
            L2(viewGroup, layoutInflater, H.getString(R.string.spread), String.valueOf(symbolInfo.d));
        } else {
            L2(viewGroup, layoutInflater, H.getString(R.string.spread), o0(R.string.floating));
        }
        L2(viewGroup, layoutInflater, H.getString(R.string.digits), String.valueOf((int) symbolInfo.e));
        L2(viewGroup, layoutInflater, H.getString(R.string.stops_levels), String.valueOf(symbolInfo.f));
        L2(viewGroup, layoutInflater, H.getString(R.string.contract_size), String.valueOf(symbolInfo.h));
        int i = symbolInfo.k;
        String str = "n/a";
        L2(viewGroup, layoutInflater, H.getString(R.string.calc_mode), i != 0 ? i != 1 ? i != 2 ? "n/a" : "Futures" : "CFD" : "Forex");
        if (symbolInfo.i != 0.0d || symbolInfo.j != 0.0d) {
            L2(viewGroup, layoutInflater, H.getString(R.string.tick_size), c03.f(symbolInfo.j, symbolInfo.e));
            L2(viewGroup, layoutInflater, H.getString(R.string.tick_value), c03.f(symbolInfo.i, symbolInfo.e));
        }
        int i2 = symbolInfo.p;
        L2(viewGroup, layoutInflater, H.getString(R.string.margin_mode), i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "n/a" : "Contract Leverage" : "Contract Index" : "Futures" : "Contract" : "Forex");
        if (symbolInfo.r == 0.0d) {
            sb = c03.f(0.0d, 1) + "%";
            d = 0.0d;
        } else {
            StringBuilder sb2 = new StringBuilder();
            d = 0.0d;
            sb2.append(c03.f(100.0d / symbolInfo.r, 1));
            sb2.append("%");
            sb = sb2.toString();
        }
        L2(viewGroup, layoutInflater, H.getString(R.string.margin_percent), sb);
        if (symbolInfo.q > d) {
            L2(viewGroup, layoutInflater, H.getString(R.string.margin_initial), c03.f(symbolInfo.q, 2));
        }
        if (symbolInfo.s > d) {
            L2(viewGroup, layoutInflater, H.getString(R.string.margin_maintenance), c03.f(symbolInfo.s, 2));
        }
        L2(viewGroup, layoutInflater, H.getString(R.string.margin_hedged), c03.f(symbolInfo.t, 2));
        if (symbolInfo.c) {
            L2(viewGroup, layoutInflater, H.getString(R.string.pending_gtc), H.getString(symbolInfo.g ? R.string.yes : R.string.no));
            if (symbolInfo.l) {
                int i3 = symbolInfo.m;
                if (i3 == 0) {
                    str = o0(R.string.swapmode_points);
                } else if (i3 == 1) {
                    str = symbolInfo.u;
                } else if (i3 == 2) {
                    str = o0(R.string.swapmode_interest);
                } else if (i3 == 3) {
                    str = symbolInfo.v;
                }
                L2(viewGroup, layoutInflater, H.getString(R.string.swapmode), str);
                L2(viewGroup, layoutInflater, H.getString(R.string.swap_long), c03.g(symbolInfo.n, 6, true));
                L2(viewGroup, layoutInflater, H.getString(R.string.swap_short), c03.g(symbolInfo.o, 6, true));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O2() {
        View findViewById;
        View s0 = s0();
        if (s0 == null || (findViewById = s0.findViewById(R.id.progress)) == null) {
            return;
        }
        findViewById.setVisibility(0);
    }

    /* renamed from: P2, reason: merged with bridge method [inline-methods] */
    public void N2(int i) {
        if (z0()) {
            return;
        }
        new a().execute(Integer.valueOf(i));
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_symbol_info, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        final int i;
        super.l1();
        D2();
        Bundle L = L();
        if (L == null || (i = L.getInt("symbol_id", -1)) == -1) {
            this.J0.g(this);
        } else {
            new Handler().postDelayed(new Runnable() { // from class: uw2
                @Override // java.lang.Runnable
                public final void run() {
                    SymbolInfoFragment.this.N2(i);
                }
            }, 300L);
        }
    }
}
