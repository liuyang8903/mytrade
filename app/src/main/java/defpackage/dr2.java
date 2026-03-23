package defpackage;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import defpackage.er2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dr2 implements er2.b {
    private final hs1 a;
    private final FragmentManager b;

    public dr2(hs1 hs1Var, FragmentManager fragmentManager) {
        v11.e(hs1Var, "orderUseCase");
        v11.e(fragmentManager, "fragmentManager");
        this.a = hs1Var;
        this.b = fragmentManager;
    }

    @Override // er2.b
    public void a(View view, TradeRecord tradeRecord) {
        v11.e(view, "view");
        switch (view.getId()) {
            case R.id.button_close /* 2131362027 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.a.b(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_close_by /* 2131362028 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.a.c(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_copy /* 2131362032 */:
                if (tradeRecord != null) {
                    this.a.d(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_delete /* 2131362036 */:
                if (tradeRecord != null && tradeRecord.e > 1) {
                    this.a.e(tradeRecord.c, this.b);
                    break;
                }
                break;
            case R.id.button_modify /* 2131362044 */:
                if (tradeRecord != null) {
                    this.a.f(tradeRecord.c);
                    break;
                }
                break;
        }
    }
}
