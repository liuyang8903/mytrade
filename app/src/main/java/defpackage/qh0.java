package defpackage;

import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class qh0 extends ac {
    private void i() {
        if (d()) {
            ImageView imageView = (ImageView) this.b.get();
            imageView.setImageDrawable(new jb(imageView.getContext(), BitmapFactory.decodeResource(imageView.getContext().getResources(), ((Integer) this.a).intValue())));
        }
    }

    @Override // defpackage.ac
    public void a() {
        i();
    }

    @Override // defpackage.ac
    public boolean d() {
        return super.d() && this.a != null;
    }
}
