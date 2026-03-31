package net.metaquotes.channels;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ma0;
import defpackage.ma2;
import defpackage.za2;
import defpackage.zx1;
import net.metaquotes.channels.ChatCropDialog;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatCropDialog extends m1 {
    private CropView L0;
    private ma0 M0;

    private int U2(Bundle bundle) {
        if (bundle != null) {
            return bundle.getInt("NAV_BACK_STACK");
        }
        return -1;
    }

    private Class V2(Bundle bundle) {
        if (bundle != null) {
            return (Class) bundle.getSerializable("VIEW_MODEL_CLASS");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(Bitmap bitmap) {
        CropView cropView = this.L0;
        if (cropView != null) {
            cropView.setSource(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        a3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        b3();
    }

    private void Z2() {
        NavHostFragment.o2(this).P();
    }

    private void a3() {
        this.M0.h(null);
        Z2();
    }

    private void b3() {
        Bitmap result = this.L0.getResult();
        this.L0.setSource(null);
        if (result != null) {
            try {
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            } catch (OutOfMemoryError unused) {
                System.gc();
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            }
        }
        this.M0.h(result);
        Z2();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.q, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        I2("Crop an image");
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        try {
            this.M0 = (ma0) new androidx.lifecycle.f0(NavHostFragment.o2(this).s(U2(L()))).b(V2(L()));
        } catch (Exception e) {
            Log.e("ChatCropDialog", e.getMessage(), e);
        }
        this.L0 = (CropView) view.findViewById(ma2.T0);
        this.M0.g().j(t0(), new zx1() { // from class: jp
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatCropDialog.this.W2((Bitmap) obj);
            }
        });
        View findViewById = view.findViewById(ma2.u);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: kp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatCropDialog.this.X2(view2);
                }
            });
        }
        View findViewById2 = view.findViewById(ma2.v);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: lp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatCropDialog.this.Y2(view2);
                }
            });
        }
    }
}
