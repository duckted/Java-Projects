import com.jme3.app.SimpleApplication;
import com.jme3.input.ChaseCamera;
import com.jme3.scene.Geometry;
import com.jme3.scene.shape.Box;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;

public class MovingCameraExample extends SimpleApplication {

    public static void main(String[] args) {
        MovingCameraExample app = new MovingCameraExample();
        app.start();
    }

    @Override
    public void simpleInitApp() {
        // Create a simple box to look at
        Box b = new Box(1, 1, 1);
        Geometry geom = new Geometry("Box", b);

        Material mat = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        mat.setColor("Color", ColorRGBA.Blue);
        geom.setMaterial(mat);

        rootNode.attachChild(geom);

        // Set up a flyCam (default free-fly camera)
        flyCam.setMoveSpeed(10); // Speed of movement
    }
}
