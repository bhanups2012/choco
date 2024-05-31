package choco.service;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import choco.dto.InventoryDTO;
import choco.dto.ProductDTO;
import choco.dto.ProductStockDTO;
import choco.dto.SubProductDTO;
import choco.model.Inventory;
import choco.model.Product;
import choco.model.ProductStock;
import choco.model.SubProduct;
import choco.repo.InventoryRepository;
import choco.repo.ProductRepository;
import choco.repo.ProductStockRepository;
import choco.repo.SubProductRepository;
import choco.service.exception.DeleteRecordException;
import choco.service.exception.PackageUnitException;

@Service
public class ProductService {

	private static List<Product> products = new ArrayList<>();

	private static Map<Long, List<SubProduct>> subProductMap = new HashMap<>();

	private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

	private static final DecimalFormat decfor = new DecimalFormat("0.00");
	
	private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Autowired
	ProductRepository productRepository;

	@Autowired
	ProductStockRepository productStockRepository;

	@Autowired
	SubProductRepository subProductRepository;

	@Autowired
	InventoryRepository inventoryRepository;

	@Autowired	
	UserService userService;

	public List<Product> getMainProductList() {
		if (products.size() == 0) {
			List<ProductDTO> dto = productRepository.findAll();
			Product product = null;
			for (ProductDTO productDTO : dto) {
				if (productDTO.isActive()) {
					product = new Product();
					product.setId(productDTO.getId());
					product.setName(productDTO.getName());
					product.setDisplayName(productDTO.getDisplayName());
					product.setCaret(productDTO.isCaret());
					product.setKg(productDTO.isKg());
					product.setBox(productDTO.isBox());
					product.setJar(productDTO.isJar());
					product.setBucket(productDTO.isBucket());
					products.add(product);
				}
			}
		}
		return products;
	}

	private Product getProductById(int productId) {
		for (Product productObj : getMainProductList()) {
			if (productObj.getId() == productId) {
				return productObj;
			}
		}
		return new Product();
	}

	private SubProduct getSubProductById(int productId, int subProductId) {
		for (SubProduct subProduct : getSubProductList().get(Long.valueOf(productId))) {
			if (subProduct.getId() == subProductId) {
				return subProduct;
			}

		}
		return new SubProduct();
	}

	public Map<Long, List<SubProduct>> getSubProductList() {
		if (subProductMap.size() == 0) {
			List<SubProductDTO> dto = subProductRepository.findAll();
			SubProduct subProduct = null;
			for (int i = 0; i < products.size(); i++) {
				int id = (int) products.get(i).getId();
				List<SubProduct> tempProducts = new ArrayList<>();
				for (SubProductDTO subProductDTO : dto) {
					if (id == ((int) subProductDTO.getProductId())) {
						subProduct = new SubProduct();
						subProduct.setId(subProductDTO.getId());
						subProduct.setProductId(subProductDTO.getProductId());
						subProduct.setName(subProductDTO.getName());
						subProduct.setDisplayName(subProductDTO.getDisplayName());
						subProduct.setPrice(subProductDTO.getPrice());
						tempProducts.add(subProduct);
					}
				}
				subProductMap.put(Long.valueOf(id), tempProducts);
			}
		}
		return subProductMap;
	}

	public void addDispatchProductStock(ProductStock productStock, String username, int addOrDispatch, int userId)
			throws Exception {
		ProductStockDTO productStockDTO = null;
		try {
			productStockDTO = new ProductStockDTO();
			productStockDTO.setUserId(userId);
			int prodId = Integer.valueOf(productStock.getProduct());
			int subProdId = Integer.valueOf(productStock.getSubProduct());
			int unit = Integer.valueOf(productStock.getTotalPackageCount());
			String weightWithKG = productStock.getPerPackageWeight();
			String sWeight = weightWithKG != null
					? productStock.getPerPackageWeight().toLowerCase().replace("k", "").replace("g", "")
					: "";
			productStockDTO.setPerPackingWeight(weightWithKG);
			productStockDTO.setProductId(prodId);
			productStockDTO.setSubProductId(subProdId);
			productStockDTO.setUnit(unit);
			productStockDTO.setPackingType(productStock.getPackageType());
			productStockDTO.setPerPackingWeight(sWeight);
			productStockDTO.setDate(productStock.getDate());
			productStockDTO.setCreateDate(LocalDateTime.now().format(formatter));
			productStockDTO.setIsActive(1);
			if (!StringUtils.isEmpty(productStock.getNote()))
				productStockDTO.setNote(productStock.getNote());

			if (addOrDispatch == EbookConstant.ADD_STOCK)
				productStockDTO.setAddOrDispatch(EbookConstant.ADD_STOCK);
			else
				productStockDTO.setAddOrDispatch(EbookConstant.DISPATCH_STOCK);

			if (unit <= 0)
				throw new Exception();

			updateStockInventory(productStockDTO, Integer.valueOf(sWeight), unit, EbookConstant.DELETE_OPERATION_FALSE,
					EbookConstant.DELETE_WEIGHT);

			productStockRepository.save(productStockDTO);
		} catch (PackageUnitException pux) {
//			productStockDTO.setIsActive(0);
//			productStockRepository.save(productStockDTO);
			throw pux;
		}

		catch (Exception e) {
			throw new Exception("fail");
		}
	}

	public List<Inventory> getInventory(String prodId) {
		List<Inventory> inventories = new ArrayList<>();
		List<InventoryDTO> dto = inventoryRepository.findByProductId(Integer.valueOf(prodId));

		Inventory inventory = null;

		for (InventoryDTO inventoryDTO : dto) {
			inventory = new Inventory();
			inventory.setProduct(inventoryDTO.getProductId());
			inventory.setSubProduct(inventoryDTO.getSubProductId());
			inventory.setName(inventoryDTO.getName());
			getSubProductQuant(inventoryDTO, inventory);
			inventories.add(inventory);
		}

		return inventories;
	}

	private void getSubProductQuant(InventoryDTO inventoryDTO, Inventory inventory) {

		switch (inventoryDTO.getProductId()) {

		case 1:
		case 2:
			inventory.setCaratWeight("<b>33KG: </b>" + getValue(inventoryDTO.getCarat33()));
			inventory.setBoxWeight("<b>15KG:</b> " + getValue(inventoryDTO.getBox15()) + " <b>, 25KG:</b> "
					+ getValue(inventoryDTO.getBox25()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		case 3:
		case 4:
		case 5:
			inventory.setCaratWeight("<b>25KG: </b>" + getValue(inventoryDTO.getCarat25()));
			StringBuilder forBox = new StringBuilder();
			forBox.append("<b>10KG:</b> " + getValue(inventoryDTO.getBox10()) + ", ");
			forBox.append("<b>15KG:</b> " + getValue(inventoryDTO.getBox15()) + ", ");
			forBox.append("<b>20KG:</b> " + getValue(inventoryDTO.getBox20()));
			if (inventoryDTO.getProductId() == 3) {
				forBox.append(", <b>25KG: </b>" + getValue(inventoryDTO.getBox25()));
			}
			inventory.setBoxWeight(forBox.toString());
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;

		case 6:
			inventory.setBucketWeight("<b>5KG:</b> " + getValue(inventoryDTO.getBucket5()) + " <b>, 20KG:</b> "
					+ getValue(inventoryDTO.getBucket20()) + "<b>, 25KG: </b>" + getValue(inventoryDTO.getBucket25()));
			inventory.setBoxWeight("<b>12KG:</b> " + getValue(inventoryDTO.getBox12()) + ", <b>15KG:</b> "
					+ getValue(inventoryDTO.getBox15()) + "<b>, 20KG:</b> " + getValue(inventoryDTO.getBox20()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;

		case 7:
			inventory.setBucketWeight("<b>5KG:</b> " + getValue(inventoryDTO.getBucket5()) + "<b>, 20KG:</b> "
					+ getValue(inventoryDTO.getBucket20()) + "<b>, 25KG:</b> " + getValue(inventoryDTO.getBucket25()));
			inventory.setBoxWeight("<b>12KG:</b> " + getValue(inventoryDTO.getBox12()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;

		case 8:
		case 9:
			inventory.setCaratWeight("<b>25KG: </b>" + getValue(inventoryDTO.getCarat25()));
			inventory.setBoxWeight("<b>10KG:</b> " + getValue(inventoryDTO.getBox10()) + "<b>, 15KG:</b>"
					+ getValue(inventoryDTO.getBox15()) + "<b>, 20KG:</b> " + getValue(inventoryDTO.getBox20())
					+ ", 25KG:</b> " + getValue(inventoryDTO.getBox25()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;

		case 11:
			inventory.setCaratWeight("<b>20KG: </b>" + getValue(inventoryDTO.getCarat20()));
			inventory.setBoxWeight("<b>50KG:</b> " + getValue(inventoryDTO.getBox50()) + "<b>, 18KG:</b> "
					+ getValue(inventoryDTO.getBox18()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		case 12:
			inventory.setCaratWeight("<b>20KG: </b>" + getValue(inventoryDTO.getCarat20()));
			inventory.setBoxWeight("<b>30KG:</b> " + getValue(inventoryDTO.getBox30()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		case 13:
		case 14:
			inventory.setCaratWeight("<b>20KG: </b>" + getValue(inventoryDTO.getCarat20()));
			inventory.setBoxWeight("<b>13KG:</b> " + getValue(inventoryDTO.getBox13()) + ", " + "<b>14KG:</b> "
					+ getValue(inventoryDTO.getBox14()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		case 15:
			inventory.setBoxWeight("<b>10KG:</b> " + getValue(inventoryDTO.getBox10()) + ", <b>15KG:</b> "
					+ getValue(inventoryDTO.getBox15())+", <b>25KG:</b> " + getValue(inventoryDTO.getBox25()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		case 16:
			inventory.setBoxWeight("<b>20KG:</b> " + getValue(inventoryDTO.getBox20()));
			inventory.setBucketWeight("<b>40KG:</b> " + getValue(inventoryDTO.getBucket40()) + "<b>, 50KG:</b> "
					+ getValue(inventoryDTO.getBucket50()));
			inventory.setTotalWeight(inventoryDTO.getTotalWeight() + " KG");
			break;
		}

	}

	public void updateStockInventory(ProductStockDTO productStockDTO, int addtOrRemoveWeight, int unit,
			boolean forDelete, int removeWeight) throws Exception {

		String packageType = productStockDTO.getPackingType();
		int addOrDispatch = productStockDTO.getAddOrDispatch();
		int prodId = productStockDTO.getProductId();
		int subProdId = productStockDTO.getSubProductId();
		InventoryDTO inventoryDTO = inventoryRepository.findByProductIdAndSubProductId(prodId, subProdId);
		if (inventoryDTO == null) {
			inventoryDTO = new InventoryDTO();
			List<SubProduct> prod = getSubProductList().get(Long.valueOf(prodId));
			String name = null;
			for (SubProduct subProduct : prod) {
				if (subProduct.getId() == subProdId) {
					name = subProduct.getDisplayName();
					break;
				}
			}

			inventoryDTO.setName(name);
			inventoryDTO.setProductId(prodId);
			inventoryDTO.setSubProductId(subProdId);
			inventoryDTO.setIsActive(1);
		}
		float totalWeight;
		if (forDelete) {
			deletePackage(unit, removeWeight, packageType, inventoryDTO);
			totalWeight = Float.valueOf(inventoryDTO.getTotalWeight()) - (removeWeight * unit);
			if (totalWeight < 0)
				throw new DeleteRecordException(
						"Added stock has been dispached. So we can not delete add stock." + totalWeight);
		} else {

			productStockDTO.setDispatchDeleteNotes(
					setPackingType(inventoryDTO, packageType, addtOrRemoveWeight, unit, addOrDispatch));

			totalWeight = Float.valueOf(inventoryDTO.getTotalWeight() == null ? "0" : inventoryDTO.getTotalWeight());
			addtOrRemoveWeight = addtOrRemoveWeight * unit;
			if (EbookConstant.ADD_STOCK == addOrDispatch) {
				totalWeight = totalWeight + addtOrRemoveWeight;
			} else {
				if (addtOrRemoveWeight > totalWeight)
					throw new Exception();
				else
					totalWeight = totalWeight - addtOrRemoveWeight;
			}
		}

		inventoryDTO.setTotalWeight(String.valueOf(totalWeight));
		inventoryRepository.save(inventoryDTO);

	}

	/**
	 * @param unit
	 * @param removeWeight
	 * @param packageType
	 * @param inventoryDTO
	 */
	private void deletePackage(int unit, int removeWeight, String packageType, InventoryDTO inventoryDTO) {
		if (packageType.equalsIgnoreCase("CARAT")) {
			if (removeWeight == 33)
				inventoryDTO.setCarat33(removePackageCount(unit, inventoryDTO.getCarat33()));
			else if (removeWeight == 25)
				inventoryDTO.setCarat25(removePackageCount(unit, inventoryDTO.getCarat25()));
			else if (removeWeight == 20)
				inventoryDTO.setCarat20(removePackageCount(unit, inventoryDTO.getCarat20()));

		} else if (packageType.equalsIgnoreCase("BOX")) {

			if (removeWeight == 10)
				inventoryDTO.setBox10(removePackageCount(unit, inventoryDTO.getBox10()));
			else if (removeWeight == 12)
				inventoryDTO.setBox12(removePackageCount(unit, inventoryDTO.getBox12()));
			else if (removeWeight == 13)
				inventoryDTO.setBox13(removePackageCount(unit, inventoryDTO.getBox13()));
			else if (removeWeight == 14)
				inventoryDTO.setBox14(removePackageCount(unit, inventoryDTO.getBox14()));
			else if (removeWeight == 15)
				inventoryDTO.setBox15(removePackageCount(unit, inventoryDTO.getBox15()));
			else if (removeWeight == 18)
				inventoryDTO.setBox18(removePackageCount(unit, inventoryDTO.getBox18()));
			else if (removeWeight == 20)
				inventoryDTO.setBox20(removePackageCount(unit, inventoryDTO.getBox20()));
			else if (removeWeight == 25)
				inventoryDTO.setBox25(removePackageCount(unit, inventoryDTO.getBox25()));
			else if (removeWeight == 30)
				inventoryDTO.setBox30(removePackageCount(unit, inventoryDTO.getBox30()));
			else if (removeWeight == 50)
				inventoryDTO.setBox50(removePackageCount(unit, inventoryDTO.getBox50()));

		} else if (packageType.equalsIgnoreCase("BUCKET")) {
			if (removeWeight == 5)
				inventoryDTO.setBucket5(removePackageCount(unit, inventoryDTO.getBucket5()));
			else if (removeWeight == 20)
				inventoryDTO.setBucket20(removePackageCount(unit, inventoryDTO.getBucket20()));
			else if (removeWeight == 25)
				inventoryDTO.setBucket25(removePackageCount(unit, inventoryDTO.getBucket25()));
			else if (removeWeight == 40)
				inventoryDTO.setBucket40(removePackageCount(unit, inventoryDTO.getBucket40()));
			else if (removeWeight == 50)
				inventoryDTO.setBucket50(removePackageCount(unit, inventoryDTO.getBucket50()));
		}
	}

	/**
	 * @param unit
	 * @param inventoryDTO
	 * @return
	 */
	private String removePackageCount(int unit, String countValue) {
		return String.valueOf(((int) getValueOFPacking(countValue)) - unit);
	}

	/**
	 * 
	 * @param inventoryDTO
	 * @param packageType
	 * @param addtOrRemoveWeight
	 * @param unit
	 * @param addOrDispatch
	 * @return
	 * @throws Exception
	 */
	private String setPackingType(InventoryDTO inventoryDTO, String packageType, int addtOrRemoveWeight, int unit,
			int addOrDispatch) throws Exception {
		StringBuilder dispatchDeleteNotes = new StringBuilder();
		switch (inventoryDTO.getProductId()) {
		case 1:
		case 2:
			if (EbookConstant.ADD_STOCK == addOrDispatch) {
				if (packageType.equalsIgnoreCase("CARAT")) {
					if (addtOrRemoveWeight == 33) {
						inventoryDTO.setCarat33(String.valueOf(findCount(inventoryDTO.getCarat33(), unit)));
					}
				} else if (packageType.equalsIgnoreCase("BOX")) {
					if (addtOrRemoveWeight == 15) {
						inventoryDTO.setBox15(String.valueOf(findCount(inventoryDTO.getBox15(), unit)));
					} else if (addtOrRemoveWeight == 25) {
						inventoryDTO.setBox25(String.valueOf(findCount(inventoryDTO.getBox25(), unit)));
					}
				}
			} else {
				float existCount = getValueOFPacking(inventoryDTO.getCarat33());
				if (addtOrRemoveWeight == 15) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox15());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "15",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 33) - (15 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat33(String.valueOf(decfor.format((dispatchBox / 33))));
						inventoryDTO.setBox15(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "33", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox15(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "15", EbookConstant.PACKAGE_BOX);
					}
				} else if (addtOrRemoveWeight == 25) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox25());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "25",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 33) - (25 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat33(String.valueOf(String.valueOf(decfor.format((dispatchBox / 33)))));
						inventoryDTO.setBox25(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "33", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox25(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "15", EbookConstant.PACKAGE_BOX);
					}
				}
			}
			break;

		case 3:
		case 4:
		case 5:
			if (EbookConstant.ADD_STOCK == addOrDispatch) {
				if (packageType.equalsIgnoreCase("CARAT")) {
					if (addtOrRemoveWeight == 25) {
						inventoryDTO.setCarat25(String.valueOf(findCount(inventoryDTO.getCarat25(), unit)));
					}
				} else if (packageType.equalsIgnoreCase("BOX")) {
					if (addtOrRemoveWeight == 15) {
						inventoryDTO.setBox15(String.valueOf(findCount(inventoryDTO.getBox15(), unit)));
					} else if (addtOrRemoveWeight == 20) {
						inventoryDTO.setBox20(String.valueOf(findCount(inventoryDTO.getBox20(), unit)));
					} else if (addtOrRemoveWeight == 25) {
						inventoryDTO.setBox25(String.valueOf(findCount(inventoryDTO.getBox25(), unit)));
					} else if (addtOrRemoveWeight == 10) {
						inventoryDTO.setBox10(String.valueOf(findCount(inventoryDTO.getBox10(), unit)));
					}

				}
			} else {

				float existCount = getValueOFPacking(inventoryDTO.getCarat25());
				if (addtOrRemoveWeight == 10) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox10());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "10",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 25) - (10 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat25(String.valueOf(decfor.format((dispatchBox / 25))));
						inventoryDTO.setBox10(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox10(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "10", EbookConstant.PACKAGE_BOX);
					}
				} else if (addtOrRemoveWeight == 15) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox15());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "15",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 25) - (15 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat25(String.valueOf(decfor.format((dispatchBox / 25))));
						inventoryDTO.setBox15(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox15(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "15", EbookConstant.PACKAGE_BOX);
					}
				} else if (addtOrRemoveWeight == 20) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox20());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "20",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 25) - (20 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat25(String.valueOf(decfor.format((dispatchBox / 25))));
						inventoryDTO.setBox20(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox20(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_BOX);
					}
				} else if (addtOrRemoveWeight == 25) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox25());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "25",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 25) - (25 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat25(String.valueOf(String.valueOf(decfor.format((dispatchBox / 25)))));
						inventoryDTO.setBox25(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox25(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_BOX);
					}
				} else if (addtOrRemoveWeight == 10) {
					float dispatchBox = 0;
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox10());
					if (existCountForBox < unit) {
						if (existCountForBox != 0) {
							unit = (unit - ((int) existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "10",
									EbookConstant.PACKAGE_BOX);
						}
						dispatchBox = ((existCount * 25) - (10 * unit));
						if (dispatchBox < 0) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						}
						inventoryDTO.setCarat25(String.valueOf(decfor.format((dispatchBox / 25))));
						inventoryDTO.setBox10(String.valueOf(0));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_CRATE);
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox10(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "10", EbookConstant.PACKAGE_BOX);
					}
				}
			}
			break;
		case 6:
		case 16:
			if (packageType.equalsIgnoreCase("BUCKET")) {

				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 5) {
						inventoryDTO.setBucket5(String.valueOf(findCount(inventoryDTO.getBucket5(), unit)));
					} else if (addtOrRemoveWeight == 20) {
						inventoryDTO.setBucket20(String.valueOf(findCount(inventoryDTO.getBucket20(), unit)));
					} else if (addtOrRemoveWeight == 25) {
						inventoryDTO.setBucket25(String.valueOf(findCount(inventoryDTO.getBucket25(), unit)));
					} else if (addtOrRemoveWeight == 40) {
						inventoryDTO.setBucket40(String.valueOf(findCount(inventoryDTO.getBucket40(), unit)));
					} else if (addtOrRemoveWeight == 50) {
						inventoryDTO.setBucket50(String.valueOf(findCount(inventoryDTO.getBucket50(), unit)));
					}
				} else {
					if (addtOrRemoveWeight == 5) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket5());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket5(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "5", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 20) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket20());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket20(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 25) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket25());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket25(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 40) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket40());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket40(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "40", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 50) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket50());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket50(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "50", EbookConstant.PACKAGE_BUCKET);
						}
					}
				}
			} else if (packageType.equalsIgnoreCase("BOX")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 12) {
						inventoryDTO.setBox12(String.valueOf(findCount(inventoryDTO.getBox12(), unit)));
					} else if (addtOrRemoveWeight == 20) {
						inventoryDTO.setBox20(String.valueOf(findCount(inventoryDTO.getBox20(), unit)));
					} else if (addtOrRemoveWeight == 15) {
						inventoryDTO.setBox15(String.valueOf(findCount(inventoryDTO.getBox15(), unit)));
					}
				} else {
					if (addtOrRemoveWeight == 12) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox12());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox12(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "12", EbookConstant.PACKAGE_BOX);
						}
					} else if (addtOrRemoveWeight == 20) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox20());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox20(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_BOX);
						}
					} else if (addtOrRemoveWeight == 15) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox15());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox15(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "15", EbookConstant.PACKAGE_BOX);
						}
					}
				}
			}
			break;
		case 7:
			if (packageType.equalsIgnoreCase("BUCKET")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 5) {
						inventoryDTO.setBucket5(String.valueOf(findCount(inventoryDTO.getBucket5(), unit)));
					} else if (addtOrRemoveWeight == 20) {
						inventoryDTO.setBucket20(String.valueOf(findCount(inventoryDTO.getBucket20(), unit)));
					} else if (addtOrRemoveWeight == 25) {
						inventoryDTO.setBucket25(String.valueOf(findCount(inventoryDTO.getBucket25(), unit)));
					}
				} else {
					if (addtOrRemoveWeight == 5) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket5());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket5(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "5", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 20) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket20());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket20(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_BUCKET);
						}
					} else if (addtOrRemoveWeight == 25) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBucket25());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBucket25(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_BUCKET);
						}
					}
				}
			} else if (packageType.equalsIgnoreCase("BOX") && addtOrRemoveWeight == 12) {

				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					inventoryDTO.setBox12(String.valueOf(findCount(inventoryDTO.getBox12(), unit)));
				} else if (addtOrRemoveWeight == 12) {
					float existCountForBox = getValueOFPacking(inventoryDTO.getBox12());
					if (existCountForBox < unit) {
						throw new PackageUnitException("Stock unit for dispatche is not availble.");
					} else {
						existCountForBox = existCountForBox - unit;
						inventoryDTO.setBox12(String.valueOf(existCountForBox));
						prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "12", EbookConstant.PACKAGE_BOX);
					}
				}
			}
			break;

		case 8:
		case 9:
		case 15:
			if (packageType.equalsIgnoreCase("BOX")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 10) {
						inventoryDTO.setBox10(String.valueOf(findCount(inventoryDTO.getBox10(), unit)));
					} else if (addtOrRemoveWeight == 15) {
						inventoryDTO.setBox15(String.valueOf(findCount(inventoryDTO.getBox15(), unit)));
					} else if (addtOrRemoveWeight == 20) {
						inventoryDTO.setBox20(String.valueOf(findCount(inventoryDTO.getBox20(), unit)));
					} else if (addtOrRemoveWeight == 25) {
						inventoryDTO.setBox25(String.valueOf(findCount(inventoryDTO.getBox25(), unit)));
					}
				} else {
					if (addtOrRemoveWeight == 10) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox10());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox10(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "10", EbookConstant.PACKAGE_BOX);
						}
					}
					if (addtOrRemoveWeight == 15) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox15());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox15(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "15", EbookConstant.PACKAGE_BOX);
						}
					}
					if (addtOrRemoveWeight == 25) {
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox25());
						if (existCountForBox < unit) {
							throw new PackageUnitException("Stock unit for dispatche is not availble.");
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox25(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "25", EbookConstant.PACKAGE_BOX);
						}
					}
				}
			} else if (packageType.equalsIgnoreCase("CARAT")) {
				if (addtOrRemoveWeight == 25) {
					inventoryDTO.setCarat25(String.valueOf(findCount(inventoryDTO.getCarat25(), unit)));
				}
			}
			break;

		case 11:
			if (packageType.equalsIgnoreCase("CARAT")) {
				if (addtOrRemoveWeight == 20) {
					inventoryDTO.setCarat20(String.valueOf(findCount(inventoryDTO.getCarat20(), unit)));
				}
			} else if (packageType.equalsIgnoreCase("BOX")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 50) {
						inventoryDTO.setBox50(String.valueOf(findCount(inventoryDTO.getBox50(), unit)));
					} else if (addtOrRemoveWeight == 18) {
						inventoryDTO.setBox18(String.valueOf(findCount(inventoryDTO.getBox18(), unit)));
					}
				} else {

					float existCount = getValueOFPacking(inventoryDTO.getCarat20());
					if (addtOrRemoveWeight == 50) {
						float dispatchBox = 0;
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox50());
						if (existCountForBox < unit) {
							if (existCountForBox != 0) {
								unit = (unit - ((int) existCountForBox));
								prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "50",
										EbookConstant.PACKAGE_BOX);
							}
							dispatchBox = ((existCount * 20) - (50 * unit));
							if (dispatchBox < 0) {
								throw new PackageUnitException("Stock unit for dispatche is not availble.");
							}
							inventoryDTO.setCarat20(String.valueOf(decfor.format((dispatchBox / 20))));
							inventoryDTO.setBox50(String.valueOf(0));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_CRATE);
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox50(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "50", EbookConstant.PACKAGE_BOX);
						}
					}
					if (addtOrRemoveWeight == 18) {
						float dispatchBox = 0;
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox18());
						if (existCountForBox < unit) {
							if (existCountForBox != 0) {
								unit = (unit - ((int) existCountForBox));
								prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "18",
										EbookConstant.PACKAGE_BOX);
							}
							dispatchBox = ((existCount * 20) - (18 * unit));
							if (dispatchBox < 0) {
								throw new PackageUnitException("Stock unit for dispatche is not availble.");
							}
							inventoryDTO.setCarat20(String.valueOf(decfor.format((dispatchBox / 20))));
							inventoryDTO.setBox18(String.valueOf(0));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_CRATE);
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox18(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "18", EbookConstant.PACKAGE_BOX);
						}
					}
				}
			}
			break;

		case 12:
			if (packageType.equalsIgnoreCase("CARAT")) {
				if (addtOrRemoveWeight == 20) {
					inventoryDTO.setCarat20(String.valueOf(findCount(inventoryDTO.getCarat20(), unit)));
				}
			} else if (packageType.equalsIgnoreCase("BOX")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 30) {
						inventoryDTO.setBox30(String.valueOf(findCount(inventoryDTO.getBox30(), unit)));
					}
				} else {
					float existCount = getValueOFPacking(inventoryDTO.getCarat20());
					if (addtOrRemoveWeight == 30) {
						float dispatchBox = 0;
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox30());
						if (existCountForBox < unit) {
							if (existCountForBox != 0) {
								unit = (unit - ((int) existCountForBox));
								prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "30",
										EbookConstant.PACKAGE_BOX);
							}
							dispatchBox = ((existCount * 20) - (30 * unit));
							if (dispatchBox < 0) {
								throw new PackageUnitException("Stock unit for dispatche is not availble.");
							}
							inventoryDTO.setCarat20(String.valueOf(decfor.format((dispatchBox / 20))));
							inventoryDTO.setBox30(String.valueOf(0));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_CRATE);
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox30(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "30", EbookConstant.PACKAGE_BOX);
						}
					}

				}
			}
			break;

		case 13:
		case 14:
			if (packageType.equalsIgnoreCase("CARAT")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 20) {
						inventoryDTO.setCarat20(String.valueOf(findCount(inventoryDTO.getCarat20(), unit)));
					}
				} else {
					float existCountForCrate = getValueOFPacking(inventoryDTO.getCarat20());
					if (existCountForCrate < unit) {
						throw new PackageUnitException("Stock unit for dispatche is not availble.");
					}
					existCountForCrate = existCountForCrate - unit;
					inventoryDTO.setCarat20(String.valueOf(existCountForCrate));
					prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_CRATE);
				}
			} else if (packageType.equalsIgnoreCase("BOX")) {
				if (EbookConstant.ADD_STOCK == addOrDispatch) {
					if (addtOrRemoveWeight == 13) {
						inventoryDTO.setBox13(String.valueOf(findCount(inventoryDTO.getBox13(), unit)));
					} else if (addtOrRemoveWeight == 14) {
						inventoryDTO.setBox14(String.valueOf(findCount(inventoryDTO.getBox14(), unit)));
					}
				} else {
					float existCount = getValueOFPacking(inventoryDTO.getCarat20());
					if (addtOrRemoveWeight == 13) {
						float dispatchBox = 0;
						float existCountForBox = getValueOFPacking(inventoryDTO.getBox13());
						if (existCountForBox < unit) {
							if (existCountForBox != 0) {
								unit = (unit - ((int) existCountForBox));
								prepareDeleteDispatchNotes(dispatchDeleteNotes, existCountForBox, "13",
										EbookConstant.PACKAGE_BOX);
							}
							dispatchBox = ((existCount * 20) - (13 * unit));
							if (dispatchBox < 0) {
								throw new PackageUnitException("Stock unit for dispatche is not availble.");
							}
							inventoryDTO.setCarat20(String.valueOf(decfor.format((dispatchBox / 20))));
							inventoryDTO.setBox13(String.valueOf(0));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "20", EbookConstant.PACKAGE_CRATE);
						} else {
							existCountForBox = existCountForBox - unit;
							inventoryDTO.setBox13(String.valueOf(existCountForBox));
							prepareDeleteDispatchNotes(dispatchDeleteNotes, unit, "13", EbookConstant.PACKAGE_BOX);
						}
					}
				}
			}
			break;

		default:
			break;
		}
		return dispatchDeleteNotes.toString();
	}

	/**
	 * It will prepare dispatch stock and store in db and will that while delete
	 * dispatch entry.
	 * 
	 * @param dispatchDeleteNotes
	 * @param existCountForBox
	 */
	private void prepareDeleteDispatchNotes(StringBuilder dispatchDeleteNotes, float units, String sWeight,
			int packageType) {
		dispatchDeleteNotes.append(sWeight).append("_").append((int) units).append("_").append(packageType).append(",");
	}

	private float findCount(String packing, int unit) {
		float count = packing != null ? Float.valueOf(packing) : 0;
		return count = count + unit;
	}

	private float getValueOFPacking(String packing) {
		return packing != null ? Float.valueOf(packing) : 0;
	}

	private String getValue(String value) {
		return (value == null ? "-" : value);
	}

	public List<ProductStock> getAddOrDispatchStockList(int addOrDispatch, String date, int productId) {

		List<ProductStock> productStocks = getAddOrDispatchStockList(addOrDispatch, date);
		List<ProductStock> productStocks2 = new LinkedList<>();

		for (ProductStock productStock : productStocks) {
			if (productStock.getProductId() == productId) {
				productStocks2.add(productStock);
			}
		}
		return productStocks2;

	}

	public List<ProductStock> getAddOrDispatchStockList(int addOrDispatch, String date) {

		List<ProductStock> productStocks = new LinkedList<ProductStock>();
		ProductStock productStock = null;
		List<ProductStockDTO> productStocksDtos = null;
		String key = null;
		Map<String, ProductStock> productStockMap = new HashMap<String, ProductStock>();

		productStocksDtos = productStockRepository.findByaddOrDispatch(addOrDispatch, date);

		if (productStocksDtos != null) {
			for (ProductStockDTO productStockDTO : productStocksDtos) {

				productStock = new ProductStock();

				SubProduct subProduct = getSubProductById(productStockDTO.getProductId(),
						productStockDTO.getSubProductId());
				int subProdId = (int) subProduct.getId();
				key = generateKey(productStockDTO, subProdId);

				ProductStock productStockTemp = productStockMap.get(key);

				if (productStockTemp == null) {

					productStock.setProductId(productStockDTO.getProductId());
					productStock.setDate(productStockDTO.getDate());
					productStock.setNote(productStockDTO.getNote());
					productStock.setPackageType(productStockDTO.getPackingType());
					productStock.setTotalPackageCount(String.valueOf(productStockDTO.getUnit()));
					productStock.setProduct(getProductById(productStockDTO.getProductId()).getDisplayName());
					productStock.setSubProduct(subProduct.getDisplayName());
					productStock.setPerPackageWeight(productStockDTO.getPerPackingWeight() + " <b>KG.</b>");
					productStockMap.put(key, productStock);
				} else {
					String totalCount = String.valueOf(
							productStockDTO.getUnit() + Integer.valueOf(productStockTemp.getTotalPackageCount()));
					String notes = productStockTemp.getNote()
							+ (productStockDTO.getNote() == null ? "" : " , " + productStockDTO.getNote());
					productStockTemp.setNote(notes);
					productStockTemp.setTotalPackageCount(totalCount);
					productStockMap.put(key, productStockTemp);
				}
			}
		}

		productStocks.addAll(productStockMap.values());
		return productStocks;
	}

	/**
	 * @param productStockDTO
	 * @param subProduct
	 * @return
	 */
	private String generateKey(ProductStockDTO productStockDTO, int subProdId) {
		StringBuilder keyBuilder = new StringBuilder();
		keyBuilder.append(subProdId).append("_").append(productStockDTO.getPackingType()).append("_")
				.append(productStockDTO.getPerPackingWeight());
		return keyBuilder.toString();
	}

	public List<ProductStock> getAddOrDispatchStockListForDelete(int addOrDispatch, String date, boolean isForDelete,
			boolean isSuperAdmin) {
		List<ProductStock> productStocks = new ArrayList<ProductStock>();
		ProductStock productStock = null;
		List<ProductStockDTO> productStocksDtos = null;

		productStocksDtos = productStockRepository.findByaddOrDispatchForDelete(addOrDispatch, date);

		if (productStocksDtos != null) {
			for (ProductStockDTO productStockDTO : productStocksDtos) {

				productStock = new ProductStock();
				SubProduct subProduct = getSubProductById(productStockDTO.getProductId(),
						productStockDTO.getSubProductId());

				productStock.setStockId((int) productStockDTO.getId());
				productStock.setDate(productStockDTO.getDate());
				productStock.setNote(productStockDTO.getNote());
				productStock.setPackageType(productStockDTO.getPackingType());
				productStock.setTotalPackageCount(String.valueOf(productStockDTO.getUnit()));
				productStock.setProduct(getProductById(productStockDTO.getProductId()).getDisplayName());
				productStock.setSubProduct(subProduct.getDisplayName());
				productStock.setPerPackageWeight(productStockDTO.getPerPackingWeight() + " <b>KG.</b>");
				productStock.setIsActive(String.valueOf(productStockDTO.getIsActive()));

				if (!isSuperAdmin) {
					LocalDateTime creteDate = LocalDateTime.parse(productStockDTO.getCreateDate(), formatter);
					creteDate = creteDate.plusHours(EbookConstant.TIME_TO_ALLOW_DELETE_HOUR);
					if (productStockDTO.getIsActive() != 0
							&& (LocalDateTime.now().isAfter(creteDate) || LocalDateTime.now().isEqual(creteDate)))
						productStock.setMessage(EbookConstant.NOT_ALLOWED_TO_DELETE);
					else
						productStock.setMessage(EbookConstant.DELETE_ALLOWED);
				} else
					productStock.setMessage(EbookConstant.DELETE_ALLOWED);
				productStocks.add(productStock);
			}
		}
		return productStocks;
	}

	public String deleteAddedStock(String stockId) throws Exception {
		long lStockId = Long.valueOf(stockId);
		ProductStockDTO productStockDTO = productStockRepository.findById(lStockId).get();
		if (productStockDTO != null && productStockDTO.getIsActive() != 0) {
			try {
				updateStockInventory(productStockDTO, Integer.valueOf(productStockDTO.getPerPackingWeight()),
						productStockDTO.getUnit(), EbookConstant.DELETE_OPERATION_TRUE,
						Integer.valueOf(productStockDTO.getPerPackingWeight()));
				productStockDTO.setIsActive(EbookConstant.IN_ACTIVE);
				productStockRepository.save(productStockDTO);
			} catch (DeleteRecordException e) {
				throw new DeleteRecordException(e.getMessage());
			} catch (Exception e) {
				throw new Exception(e);
			}

		} else {
			throw new NullPointerException();
		}
		return productStockDTO.getDate();
	}

	public String deleteDispatchStock(String stockId) {
		long lStockId = Long.valueOf(stockId);
		ProductStockDTO productStockDTO = productStockRepository.findById(lStockId).get();
		if (productStockDTO != null) {
			String dispatchNotes = productStockDTO.getDispatchDeleteNotes();
			String[] dispatchNotesList = null;
			if (!dispatchNotes.isEmpty())
				dispatchNotesList = dispatchNotes.split(",");
			else
				return productStockDTO.getDate();

			InventoryDTO inventoryDTO = inventoryRepository
					.findByProductIdAndSubProductId(productStockDTO.getProductId(), productStockDTO.getSubProductId());
			if (inventoryDTO != null) {
				int weight = Integer.valueOf(productStockDTO.getPerPackingWeight());
				float totalWeight = productStockDTO.getUnit() * weight;
				inventoryDTO
						.setTotalWeight(String.valueOf((Float.valueOf(inventoryDTO.getTotalWeight()) + totalWeight)));

				int removeWeightFromDBNotes = Integer.valueOf(dispatchNotesList[0].split("_")[0]);
				int unitFromDBNotes = Integer.valueOf(dispatchNotesList[0].split("_")[1]);
				if (inventoryDTO.getProductId() == 1 || inventoryDTO.getProductId() == 2) {
					if (removeWeightFromDBNotes == 25) {
						inventoryDTO
								.setBox25(String.valueOf((Float.valueOf(inventoryDTO.getBox25()) + unitFromDBNotes)));
					} else if (removeWeightFromDBNotes == 15) {
						inventoryDTO
								.setBox15(String.valueOf((Float.valueOf(inventoryDTO.getBox15()) + unitFromDBNotes)));
					}
					if (removeWeightFromDBNotes == 33) {
						totalWeight = totalWeight / 33;
						totalWeight = totalWeight + Float.valueOf(inventoryDTO.getCarat33());
						inventoryDTO.setCarat33(String.valueOf(decfor.format((totalWeight))));
					} else {
						try {
							totalWeight = totalWeight - (removeWeightFromDBNotes * unitFromDBNotes);
							totalWeight = (totalWeight / 33) + Float.valueOf(inventoryDTO.getCarat33());
							inventoryDTO.setCarat33(String.valueOf(decfor.format(totalWeight)));
						} catch (Exception e) {
						}
					}
				} else if (inventoryDTO.getProductId() == 3 || inventoryDTO.getProductId() == 4
						|| inventoryDTO.getProductId() == 5) {
					String packageType = dispatchNotesList[0].split("_")[2];
					if (packageType.equals("2") && removeWeightFromDBNotes == 25) {
						inventoryDTO
								.setBox25(String.valueOf((Float.valueOf(inventoryDTO.getBox25()) + unitFromDBNotes)));
					} else if (packageType.equals("2") && removeWeightFromDBNotes == 15) {
						inventoryDTO
								.setBox15(String.valueOf((Float.valueOf(inventoryDTO.getBox15()) + unitFromDBNotes)));
					} else if (packageType.equals("2") && removeWeightFromDBNotes == 20) {
						inventoryDTO
								.setBox20(String.valueOf((Float.valueOf(inventoryDTO.getBox20()) + unitFromDBNotes)));
					}

					if (packageType.equals("1") && removeWeightFromDBNotes == 25) {
						totalWeight = totalWeight / 25;
						totalWeight = totalWeight + Float.valueOf(inventoryDTO.getCarat25());
						inventoryDTO.setCarat25(String.valueOf(decfor.format((totalWeight))));
					} else {
						try {
							totalWeight = totalWeight - (removeWeightFromDBNotes * unitFromDBNotes);
							totalWeight = (totalWeight / 25) + Float.valueOf(inventoryDTO.getCarat25());
							inventoryDTO.setCarat25(String.valueOf(decfor.format(totalWeight)));
						} catch (Exception e) {
						}
					}
				} else if (inventoryDTO.getProductId() == 11) {
					String packageType = dispatchNotesList[0].split("_")[2];
					if (packageType.equals("2") && removeWeightFromDBNotes == 50) {
						inventoryDTO
								.setBox50(String.valueOf((Float.valueOf(inventoryDTO.getBox50()) + unitFromDBNotes)));
					} else if (packageType.equals("2") && removeWeightFromDBNotes == 18) {
						inventoryDTO
								.setBox18(String.valueOf((Float.valueOf(inventoryDTO.getBox18()) + unitFromDBNotes)));
					}

					if (packageType.equals("1") && removeWeightFromDBNotes == 20) {
						totalWeight = totalWeight / 20;
						totalWeight = totalWeight + Float.valueOf(inventoryDTO.getCarat20());
						inventoryDTO.setCarat20(String.valueOf(decfor.format((totalWeight))));
					} else {
						try {
							totalWeight = totalWeight - (removeWeightFromDBNotes * unitFromDBNotes);
							totalWeight = (totalWeight / 20) + Float.valueOf(inventoryDTO.getCarat20());
							inventoryDTO.setCarat20(String.valueOf(decfor.format(totalWeight)));
						} catch (Exception e) {
						}
					}
				} else if (inventoryDTO.getProductId() == 12) {
					String packageType = dispatchNotesList[0].split("_")[2];
					if (packageType.equals("2") && removeWeightFromDBNotes == 30) {
						inventoryDTO
								.setBox30(String.valueOf((Float.valueOf(inventoryDTO.getBox30()) + unitFromDBNotes)));
					}
					if (packageType.equals("1") && removeWeightFromDBNotes == 20) {
						totalWeight = totalWeight / 20;
						totalWeight = totalWeight + Float.valueOf(inventoryDTO.getCarat20());
						inventoryDTO.setCarat20(String.valueOf(decfor.format((totalWeight))));
					} else {
						try {
							totalWeight = totalWeight - (removeWeightFromDBNotes * unitFromDBNotes);
							totalWeight = (totalWeight / 20) + Float.valueOf(inventoryDTO.getCarat20());
							inventoryDTO.setCarat20(String.valueOf(decfor.format(totalWeight)));
						} catch (Exception e) {
						}
					}
				} else if (inventoryDTO.getProductId() == 13 || inventoryDTO.getProductId() == 14) {

					String packageType = dispatchNotesList[0].split("_")[2];
					if (packageType.equals("2") && removeWeightFromDBNotes == 13) {
						inventoryDTO
								.setBox13(String.valueOf((Float.valueOf(inventoryDTO.getBox13()) + unitFromDBNotes)));
					}
					if (packageType.equals("1") && removeWeightFromDBNotes == 20) {
						totalWeight = totalWeight / 20;
						totalWeight = totalWeight + Float.valueOf(inventoryDTO.getCarat20());
						inventoryDTO.setCarat20(String.valueOf(decfor.format((totalWeight))));
					} else {
						try {
							totalWeight = totalWeight - (removeWeightFromDBNotes * unitFromDBNotes);
							totalWeight = (totalWeight / 20) + Float.valueOf(inventoryDTO.getCarat20());
							inventoryDTO.setCarat20(String.valueOf(decfor.format(totalWeight)));
						} catch (Exception e) {
						}
					}
				} else if (inventoryDTO.getProductId() == 6 || inventoryDTO.getProductId() == 7
						|| inventoryDTO.getProductId() == 8 || inventoryDTO.getProductId() == 9
						|| inventoryDTO.getProductId() == 15 || inventoryDTO.getProductId() == 16) {
					String packageType = dispatchNotesList[0].split("_")[2];

					if (packageType.equals(EbookConstant.S_PACKAGE_BOX) && removeWeightFromDBNotes == 10) {
						inventoryDTO.setBox10(String.valueOf(Float.valueOf(inventoryDTO.getBox10()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BOX) && removeWeightFromDBNotes == 12) {
						inventoryDTO.setBox12(String.valueOf(Float.valueOf(inventoryDTO.getBox12()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BOX) && removeWeightFromDBNotes == 25) {
						inventoryDTO.setBox25(String.valueOf(Float.valueOf(inventoryDTO.getBox25()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BOX) && removeWeightFromDBNotes == 15) {
						inventoryDTO.setBox15(String.valueOf(Float.valueOf(inventoryDTO.getBox15()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BOX) && removeWeightFromDBNotes == 20) {
						inventoryDTO.setBox20(String.valueOf(Float.valueOf(inventoryDTO.getBox20()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BUCKET) && removeWeightFromDBNotes == 5) {
						inventoryDTO
								.setBucket5(String.valueOf(Float.valueOf(inventoryDTO.getBucket5()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BUCKET) && removeWeightFromDBNotes == 20) {
						inventoryDTO.setBucket20(
								String.valueOf(Float.valueOf(inventoryDTO.getBucket20()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BUCKET) && removeWeightFromDBNotes == 25) {
						inventoryDTO.setBucket25(
								String.valueOf(Float.valueOf(inventoryDTO.getBucket25()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BUCKET) && removeWeightFromDBNotes == 40) {
						inventoryDTO.setBucket40(
								String.valueOf(Float.valueOf(inventoryDTO.getBucket40()) + unitFromDBNotes));
					} else if (packageType.equals(EbookConstant.S_PACKAGE_BUCKET) && removeWeightFromDBNotes == 50) {
						inventoryDTO.setBucket50(
								String.valueOf(Float.valueOf(inventoryDTO.getBucket50()) + unitFromDBNotes));
					}
				}
			}

			inventoryRepository.save(inventoryDTO);
			productStockDTO.setIsActive(EbookConstant.IN_ACTIVE);
			productStockRepository.save(productStockDTO);
		}
		return productStockDTO.getDate();
	}

	
		
	/**
	 * This function will clean up addDispatchStock table data. 
	 */
	public void addDispatchTableCleanUp() {
		String sAddDispatchLatestDate = productStockRepository.findMaxDate();
		if(sAddDispatchLatestDate != null) {
			LocalDate addDispatchLatestDate = LocalDate.parse(sAddDispatchLatestDate, dateFormatter);
			LocalDate currentDate = LocalDate.now();
			if(addDispatchLatestDate.isBefore(currentDate)) {
				productStockRepository.deleteAll();
			}
		}
		
	}
}
