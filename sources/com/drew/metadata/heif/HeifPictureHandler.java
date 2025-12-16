package com.drew.metadata.heif;

import com.drew.imaging.heif.HeifHandler;
import com.drew.lang.RandomAccessStreamReader;
import com.drew.lang.SequentialByteArrayReader;
import com.drew.lang.SequentialReader;
import com.drew.lang.annotations.NotNull;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifReader;
import com.drew.metadata.heif.boxes.AuxiliaryTypeProperty;
import com.drew.metadata.heif.boxes.Box;
import com.drew.metadata.heif.boxes.ColourInformationBox;
import com.drew.metadata.heif.boxes.ImageRotationBox;
import com.drew.metadata.heif.boxes.ImageSpatialExtentsProperty;
import com.drew.metadata.heif.boxes.ItemInfoBox;
import com.drew.metadata.heif.boxes.ItemLocationBox;
import com.drew.metadata.heif.boxes.ItemProtectionBox;
import com.drew.metadata.heif.boxes.PixelInformationBox;
import com.drew.metadata.heif.boxes.PrimaryItemBox;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/metadata-extractor-2.19.0.jar:com/drew/metadata/heif/HeifPictureHandler.class */
public class HeifPictureHandler extends HeifHandler<HeifDirectory> {
    private static final Set<String> boxesCanProcess = new HashSet(Arrays.asList(HeifBoxTypes.BOX_ITEM_PROTECTION, HeifBoxTypes.BOX_PRIMARY_ITEM, HeifBoxTypes.BOX_ITEM_INFO, HeifBoxTypes.BOX_ITEM_LOCATION, HeifBoxTypes.BOX_IMAGE_SPATIAL_EXTENTS, HeifBoxTypes.BOX_AUXILIARY_TYPE_PROPERTY, HeifBoxTypes.BOX_IMAGE_ROTATION, HeifBoxTypes.BOX_COLOUR_INFO, HeifBoxTypes.BOX_PIXEL_INFORMATION));
    private static final Set<String> itemsCanProcess = new HashSet(Collections.singletonList(HeifItemTypes.ITEM_EXIF));
    private static final Set<String> containersCanProcess = new HashSet(Arrays.asList(HeifContainerTypes.BOX_IMAGE_PROPERTY, HeifContainerTypes.BOX_ITEM_PROPERTY, HeifContainerTypes.BOX_MEDIA_DATA));
    ItemProtectionBox itemProtectionBox;
    PrimaryItemBox primaryItemBox;
    ItemInfoBox itemInfoBox;
    ItemLocationBox itemLocationBox;

    public HeifPictureHandler(Metadata metadata) {
        super(metadata);
    }

    @Override // com.drew.imaging.heif.HeifHandler
    protected boolean shouldAcceptBox(@NotNull Box box) {
        return boxesCanProcess.contains(box.type);
    }

    @Override // com.drew.imaging.heif.HeifHandler
    protected boolean shouldAcceptContainer(@NotNull Box box) {
        return containersCanProcess.contains(box.type);
    }

    @Override // com.drew.imaging.heif.HeifHandler
    protected HeifHandler<?> processBox(@NotNull Box box, @NotNull byte[] payload) throws IOException {
        SequentialReader reader = new SequentialByteArrayReader(payload);
        if (box.type.equals(HeifBoxTypes.BOX_ITEM_PROTECTION)) {
            this.itemProtectionBox = new ItemProtectionBox(reader, box);
        } else if (box.type.equals(HeifBoxTypes.BOX_PRIMARY_ITEM)) {
            this.primaryItemBox = new PrimaryItemBox(reader, box);
        } else if (box.type.equals(HeifBoxTypes.BOX_ITEM_INFO)) {
            this.itemInfoBox = new ItemInfoBox(reader, box);
            this.itemInfoBox.addMetadata(this.directory);
        } else if (box.type.equals(HeifBoxTypes.BOX_ITEM_LOCATION)) {
            this.itemLocationBox = new ItemLocationBox(reader, box);
        } else if (box.type.equals(HeifBoxTypes.BOX_IMAGE_SPATIAL_EXTENTS)) {
            ImageSpatialExtentsProperty imageSpatialExtentsProperty = new ImageSpatialExtentsProperty(reader, box);
            imageSpatialExtentsProperty.addMetadata(this.directory);
        } else if (box.type.equals(HeifBoxTypes.BOX_AUXILIARY_TYPE_PROPERTY)) {
            new AuxiliaryTypeProperty(reader, box);
        } else if (box.type.equals(HeifBoxTypes.BOX_IMAGE_ROTATION)) {
            ImageRotationBox imageRotationBox = new ImageRotationBox(reader, box);
            imageRotationBox.addMetadata(this.directory);
        } else if (box.type.equals(HeifBoxTypes.BOX_COLOUR_INFO)) {
            ColourInformationBox colourInformationBox = new ColourInformationBox(reader, box, this.metadata);
            colourInformationBox.addMetadata(this.directory);
        } else if (box.type.equals(HeifBoxTypes.BOX_PIXEL_INFORMATION)) {
            PixelInformationBox pixelInformationBox = new PixelInformationBox(reader, box);
            pixelInformationBox.addMetadata(this.directory);
        }
        return this;
    }

    @Override // com.drew.imaging.heif.HeifHandler
    protected void processContainer(@NotNull Box box, @NotNull SequentialReader reader) throws IOException {
        if (box.type.equals(HeifContainerTypes.BOX_MEDIA_DATA) && this.itemInfoBox != null && this.itemLocationBox != null) {
            for (ItemLocationBox.Extent extent : this.itemLocationBox.getExtents()) {
                ItemInfoBox.ItemInfoEntry infoEntry = this.itemInfoBox.getEntry(extent.getItemId());
                long bytesToSkip = extent.getOffset() - reader.getPosition();
                if (bytesToSkip > 0) {
                    reader.skip(bytesToSkip);
                }
                if (shouldHandleItem(infoEntry)) {
                    handleItem(infoEntry, new SequentialByteArrayReader(reader.getBytes((int) extent.getLength())));
                }
            }
        }
    }

    private boolean shouldHandleItem(ItemInfoBox.ItemInfoEntry infoEntry) {
        return itemsCanProcess.contains(infoEntry.getItemType());
    }

    private void handleItem(@NotNull ItemInfoBox.ItemInfoEntry entry, @NotNull SequentialByteArrayReader payloadReader) throws IOException {
        if (entry.getItemType().equals(HeifItemTypes.ITEM_EXIF)) {
            long tiffHeaderOffset = payloadReader.getUInt32();
            if (tiffHeaderOffset > payloadReader.available()) {
                return;
            }
            payloadReader.skip(tiffHeaderOffset);
            ByteArrayInputStream tiffStream = new ByteArrayInputStream(payloadReader.getBytes(payloadReader.available()));
            new ExifReader().extract(new RandomAccessStreamReader(tiffStream), this.metadata);
        }
    }

    @Override // com.drew.imaging.heif.HeifHandler
    protected HeifDirectory getDirectory() {
        return new HeifDirectory();
    }
}
