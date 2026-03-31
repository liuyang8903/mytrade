package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class m21 {
    private static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = 1;
        while (true) {
            if (i4 <= i2 && i3 <= i) {
                return i5;
            }
            i3 /= 2;
            i4 /= 2;
            i5 *= 2;
        }
    }

    private static int b(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    public static Bitmap c(String str, int i, int[] iArr) {
        if (str == null) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                int available = fileInputStream.available();
                byte[] bArr = new byte[available];
                if (fileInputStream.read(bArr) != available) {
                    fileInputStream.close();
                    return null;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                    if (iArr != null && iArr.length >= 2) {
                        iArr[0] = options.outWidth;
                        iArr[1] = options.outHeight;
                    }
                    options.inSampleSize = a(options, i, i);
                    options.inJustDecodeBounds = false;
                    byteArrayInputStream.reset();
                    Bitmap decodeStream = BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                    Bitmap d = decodeStream != null ? d(str, decodeStream) : null;
                    byteArrayInputStream.close();
                    fileInputStream.close();
                    return d;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | OutOfMemoryError unused) {
            return null;
        }
    }

    public static Bitmap d(String str, Bitmap bitmap) {
        try {
            int b = b(new ExifInterface(str).getAttributeInt("Orientation", 1));
            Matrix matrix = new Matrix();
            if (b != 0) {
                matrix.preRotate(b);
            }
            try {
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (IOException unused) {
                return bitmap;
            }
        } catch (IOException unused2) {
            return bitmap;
        }
    }
}
