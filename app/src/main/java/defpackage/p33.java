package defpackage;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import defpackage.q33;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p33 implements q33.b {
    private final h02 a;
    private final FragmentManager b;

    public p33(h02 h02Var, FragmentManager fragmentManager) {
        k61.e(h02Var, "orderUseCase");
        k61.e(fragmentManager, "fragmentManager");
        this.a = h02Var;
        this.b = fragmentManager;
    }

    @Override // q33.b
    public void a(View view, TradeRecord tradeRecord) {
        k61.e(view, "view");
        switch (view.getId()) {
            case R.id.button_close /* 2131362042 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.a.b(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_close_by /* 2131362043 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.a.c(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_copy /* 2131362047 */:
                if (tradeRecord != null) {
                    this.a.d(tradeRecord.c);
                    break;
                }
                break;
            case R.id.button_delete /* 2131362051 */:
                if (tradeRecord != null && tradeRecord.e > 1) {
                    this.a.e(tradeRecord.c, this.b);
                    break;
                }
                break;
            case R.id.button_modify /* 2131362059 */:
                if (tradeRecord != null) {
                    this.a.f(tradeRecord.c);
                    break;
                }
                break;
        }
    }
}
