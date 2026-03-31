package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.a;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.CropView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lu extends n01 {
    private CropView M0;
    private Bitmap N0;
    private e21 O0;

    public static /* synthetic */ void Z2(DialogInterface dialogInterface) {
        if (dialogInterface instanceof a) {
            ((a) dialogInterface).r().O0(false);
        }
    }

    private void a3() {
        CropView cropView = (CropView) F2(ma2.T0);
        this.M0 = cropView;
        cropView.setSource(this.N0);
        F2(ma2.z).setOnClickListener(new View.OnClickListener() { // from class: iu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lu.this.b3(view);
            }
        });
        F2(ma2.G).setOnClickListener(new View.OnClickListener() { // from class: ju
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lu.this.c3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        d3();
    }

    private void d3() {
        Bitmap result = this.M0.getResult();
        if (result != null) {
            try {
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
                System.gc();
                result = Bitmap.createScaledBitmap(result, ChatMessage.OVERRIDE, ChatMessage.OVERRIDE, true);
            }
        }
        e21 e21Var = this.O0;
        if (e21Var != null) {
            e21Var.a(result);
        }
        n2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.f;
    }

    @Override // defpackage.kg
    public String I2() {
        return lu.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        a3();
    }

    public lu e3(Bitmap bitmap) {
        this.N0 = bitmap;
        return this;
    }

    public lu f3(e21 e21Var) {
        this.O0 = e21Var;
        return this;
    }

    @Override // defpackage.kg, com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        s2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ku
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                lu.Z2(dialogInterface);
            }
        });
        return s2;
    }
}
